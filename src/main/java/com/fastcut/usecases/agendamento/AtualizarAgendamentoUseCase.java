package com.fastcut.usecases.agendamento;

import com.fastcut.dtos.mappers.AgendamentoMapper;
import com.fastcut.dtos.requests.AtualizarAgendamentoRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.entities.Servico;
import com.fastcut.entities.Usuario;
import com.fastcut.enums.StatusAgendamento;
import com.fastcut.exceptions.AgendamentoNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.ServicoNotFoundException;

import com.fastcut.services.AgendamentoService;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.services.ServicoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class AtualizarAgendamentoUseCase {

    private final AgendamentoService agendamentoService;
    private final AgendamentoMapper agendamentoMapper;
    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final ServicoService servicoService;

    public AtualizarAgendamentoUseCase(AgendamentoService agendamentoService, AgendamentoMapper agendamentoMapper,
                                       BarbeiroBarbeariaService barbeiroBarbeariaService, ServicoService servicoService) {
        this.agendamentoService = agendamentoService;
        this.agendamentoMapper = agendamentoMapper;
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.servicoService = servicoService;
    }

    @Transactional
    public AgendamentoResponse execute(UUID id, AtualizarAgendamentoRequest request) {
        // Buscar agendamento existente
        Agendamento agendamento = agendamentoService.findById(id)
            .orElseThrow(() -> new AgendamentoNotFoundException(id));

        // Validar se o agendamento pode ser atualizado
        validarPodeAtualizar(agendamento, request);

        // Calcular valores alvo (considerando alterações de barbeiro e/ou dataHora)
        UUID barbeiroAlvoId = request.getBarbeiroId() != null ? request.getBarbeiroId() : agendamento.getBarbeiro().getId();
        LocalDateTime dataHoraAlvo = request.getDataHoraAgendamento() != null ? request.getDataHoraAgendamento() : agendamento.getDataHoraAgendamento();

        // Validar disponibilidade de horário se houve mudança de barbeiro ou dataHora
        if (!barbeiroAlvoId.equals(agendamento.getBarbeiro().getId()) || !dataHoraAlvo.equals(agendamento.getDataHoraAgendamento())) {
            validarDisponibilidadeHorario(id, dataHoraAlvo, barbeiroAlvoId);
        }

        // Carregar entidades informadas para atualização
        Usuario novoBarbeiro = null;
        if (request.getBarbeiroId() != null) {
            BarbeiroBarbearia vinculo = barbeiroBarbeariaService.findByBarbeiroIdAndBarbeariaId(
                    request.getBarbeiroId(), agendamento.getBarbearia().getId());
            if (vinculo == null) {
                throw new BusinessRuleException("Barbeiro não está vinculado à barbearia do agendamento");
            }
            if (!vinculo.getAtivo()) {
                throw new BusinessRuleException("Barbeiro não está ativo nesta barbearia");
            }
            if (!vinculo.getBarbeiro().getAtivo()) {
                throw new BusinessRuleException("Barbeiro está inativo e não pode atender");
            }
            novoBarbeiro = vinculo.getBarbeiro();
        }

        Servico novoServico = null;
        if (request.getServicoId() != null) {
            novoServico = servicoService.findById(request.getServicoId())
                    .orElseThrow(() -> new ServicoNotFoundException(request.getServicoId()));
            if (!novoServico.isAtivo()) {
                throw new BusinessRuleException("Serviço não está ativo");
            }
        }

        // Atualizar dados da entidade (preço será derivado do serviço quando informado)
        agendamentoMapper.updateEntity(agendamento, request, novoBarbeiro, novoServico);

        // Salvar usando o service existente
        Agendamento agendamentoAtualizado = agendamentoService.update(agendamento);

        // Converter entidade para response
        return agendamentoMapper.toResponse(agendamentoAtualizado);
    }

    private void validarPodeAtualizar(Agendamento agendamento, AtualizarAgendamentoRequest request) {
        StatusAgendamento statusAtual = agendamento.getStatus();

        // Não permitir atualização de agendamentos finalizados ou cancelados
        if (StatusAgendamento.CONCLUIDO.equals(statusAtual) || StatusAgendamento.CANCELADO.equals(statusAtual)) {
            throw new BusinessRuleException(
                "Não é possível atualizar agendamentos com status " + statusAtual
            );
        }

        // Se está tentando alterar para um status final, validar regras específicas
        if (request.getStatus() != null) {
            validarMudancaStatus(statusAtual, request.getStatus());
        }

        // Validar se o horário não é no passado (se foi informado)
        if (request.getDataHoraAgendamento() != null && request.getDataHoraAgendamento().isBefore(LocalDateTime.now())) {
            throw new BusinessRuleException("Não é possível alterar para uma data/hora no passado");
        }
    }

    private void validarMudancaStatus(StatusAgendamento statusAtual, StatusAgendamento novoStatus) {
        // Definir transições válidas de status
        boolean transicaoValida = switch (statusAtual) {
            case AGENDADO -> StatusAgendamento.CONFIRMADO.equals(novoStatus) || 
                           StatusAgendamento.CANCELADO.equals(novoStatus);
            case CONFIRMADO -> StatusAgendamento.EM_ANDAMENTO.equals(novoStatus) || 
                              StatusAgendamento.CANCELADO.equals(novoStatus);
            case EM_ANDAMENTO -> StatusAgendamento.CONCLUIDO.equals(novoStatus);
            default -> false;
        };

        if (!transicaoValida) {
            throw new BusinessRuleException(
                String.format("Transição de status inválida: %s -> %s", statusAtual, novoStatus)
            );
        }
    }

    private void validarDisponibilidadeHorario(UUID agendamentoId, LocalDateTime novaDataHora, UUID barbeiroId) {
        boolean horarioOcupado = agendamentoService.existsByBarbeiroIdAndDataHoraAgendamentoAndStatusInAndIdNot(
            barbeiroId,
            novaDataHora,
            java.util.Arrays.asList(StatusAgendamento.AGENDADO, StatusAgendamento.CONFIRMADO, StatusAgendamento.EM_ANDAMENTO),
            agendamentoId
        );

        if (horarioOcupado) {
            throw new BusinessRuleException(
                "Horário não disponível. O barbeiro já possui um agendamento neste horário"
            );
        }
    }
}