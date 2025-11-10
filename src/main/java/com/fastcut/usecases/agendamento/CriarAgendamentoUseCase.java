package com.fastcut.usecases.agendamento;

import com.fastcut.dtos.mappers.AgendamentoMapper;
import com.fastcut.dtos.requests.CriarAgendamentoRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.entities.Servico;
import com.fastcut.entities.Usuario;
import com.fastcut.exceptions.BarbeiroInactiveException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.ServicoNotFoundException;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.services.ServicoService;
import com.fastcut.services.UsuarioService;
import com.fastcut.enums.StatusAgendamento;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class CriarAgendamentoUseCase {

    private final AgendamentoService agendamentoService;
    private final UsuarioService usuarioService;
    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final ServicoService servicoService;
    private final AgendamentoMapper agendamentoMapper;

    public CriarAgendamentoUseCase(AgendamentoService agendamentoService, UsuarioService usuarioService, 
                                  BarbeiroBarbeariaService barbeiroBarbeariaService, ServicoService servicoService, 
                                  AgendamentoMapper agendamentoMapper) {
        this.agendamentoService = agendamentoService;
        this.usuarioService = usuarioService;
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.servicoService = servicoService;
        this.agendamentoMapper = agendamentoMapper;
    }

    @Transactional
    public AgendamentoResponse execute(CriarAgendamentoRequest request) {
        // Validar cliente
        Usuario cliente = validarCliente(request.getClienteId());

        // Validar barbeiro e se está ativo (vinculação específica à barbearia informada)
        BarbeiroBarbearia barbeiroBarbearia = validarBarbeiro(request.getBarbeiroId(), request.getBarbeariaId());

        // Validar serviço
        Servico servico = validarServico(request.getServicoId());

        // Validar disponibilidade de horário
        validarDisponibilidadeHorario(request);

        // Converter DTO para entidade
        Agendamento agendamento = agendamentoMapper.toEntity(request, cliente, barbeiroBarbearia.getBarbeiro(), barbeiroBarbearia.getBarbearia(), servico);

        // Salvar usando o service existente
        Agendamento agendamentoSalvo = agendamentoService.save(agendamento);

        // Converter entidade para response
        return agendamentoMapper.toResponse(agendamentoSalvo);
    }

    private Usuario validarCliente(UUID clienteId) {
        Usuario cliente = usuarioService.findById(clienteId)
            .orElseThrow(() -> new UsuarioNotFoundException(clienteId));

        if (!cliente.getAtivo()) {
            throw new BusinessRuleException("Cliente está inativo e não pode fazer agendamentos");
        }

        return cliente;
    }

    private BarbeiroBarbearia validarBarbeiro(UUID barbeiroId, UUID barbeariaId) {
        BarbeiroBarbearia barbeiroBarbearia = barbeiroBarbeariaService.findByBarbeiroIdAndBarbeariaId(barbeiroId, barbeariaId);

        if (barbeiroBarbearia == null) {
            throw new BusinessRuleException("Barbeiro não está vinculado à barbearia informada");
        }

        if (!barbeiroBarbearia.getBarbeiro().getAtivo()) {
            throw new BarbeiroInactiveException(barbeiroId);
        }

        if (!barbeiroBarbearia.getAtivo()) {
            throw new BusinessRuleException("Barbeiro não está ativo nesta barbearia");
        }

        return barbeiroBarbearia;
    }

    private Servico validarServico(UUID servicoId) {
        Servico servico = servicoService.findById(servicoId)
            .orElseThrow(() -> new ServicoNotFoundException(servicoId));

        if (!servico.isAtivo()) {
            throw new BusinessRuleException("Serviço não está ativo");
        }

        return servico;
    }

    private void validarDisponibilidadeHorario(CriarAgendamentoRequest request) {
        LocalDateTime dataHora = request.getDataHoraAgendamento();
        
        // Verificar se já existe agendamento no mesmo horário para o barbeiro
        boolean horarioOcupado = agendamentoService.existsByBarbeiroIdAndDataHoraAgendamentoAndStatusIn(
            request.getBarbeiroId(),
            dataHora,
            java.util.Arrays.asList(StatusAgendamento.AGENDADO, StatusAgendamento.CONFIRMADO, StatusAgendamento.EM_ANDAMENTO)
        );

        if (horarioOcupado) {
            throw new BusinessRuleException(
                "Horário não disponível. O barbeiro já possui um agendamento neste horário"
            );
        }

        // Verificar se o horário não é no passado
        if (dataHora.isBefore(LocalDateTime.now())) {
            throw new BusinessRuleException("Não é possível agendar para uma data/hora no passado");
        }
    }
}