package com.fastcut.usecases.avaliacao;

import com.fastcut.dtos.mappers.AvaliacaoBarbeiroMapper;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeiroResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.AvaliacaoBarbeiro;
import com.fastcut.entities.Usuario;
import com.fastcut.enums.TipoUsuario;
import com.fastcut.exceptions.AgendamentoNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.AvaliacaoBarbeiroService;
import com.fastcut.services.UsuarioService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CriarAvaliacaoBarbeiroUseCase {

    private final AvaliacaoBarbeiroService avaliacaoBarbeiroService;
    private final UsuarioService usuarioService;
    private final AgendamentoService agendamentoService;
    private final AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper;

    public CriarAvaliacaoBarbeiroUseCase(AvaliacaoBarbeiroService avaliacaoBarbeiroService, UsuarioService usuarioService, 
                                        AgendamentoService agendamentoService, AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper) {
        this.avaliacaoBarbeiroService = avaliacaoBarbeiroService;
        this.usuarioService = usuarioService;
        this.agendamentoService = agendamentoService;
        this.avaliacaoBarbeiroMapper = avaliacaoBarbeiroMapper;
    }

    @Transactional
    public AvaliacaoBarbeiroResponse execute(CriarAvaliacaoBarbeiroRequest request) {
        // Validar cliente
        Usuario cliente = validarCliente(request.getClienteId());

        // Validar barbeiro
        Usuario barbeiro = validarBarbeiro(request.getBarbeiroId());

        // Validar agendamento
        Agendamento agendamento = validarAgendamento(request.getAgendamentoId(), cliente, barbeiro);

        // Validar se já existe avaliação para este agendamento
        validarAvaliacaoDuplicada(request.getAgendamentoId());

        // Converter DTO para entidade
        AvaliacaoBarbeiro avaliacao = avaliacaoBarbeiroMapper.toEntity(request, cliente, barbeiro, agendamento);

        // Salvar usando o service existente
        AvaliacaoBarbeiro avaliacaoSalva = avaliacaoBarbeiroService.save(avaliacao);

        // Converter entidade para response
        return avaliacaoBarbeiroMapper.toResponse(avaliacaoSalva);
    }

    private Usuario validarCliente(java.util.UUID clienteId) {
        Usuario cliente = usuarioService.findById(clienteId)
            .orElseThrow(() -> new UsuarioNotFoundException(clienteId));

        if (!cliente.getAtivo()) {
            throw new BusinessRuleException("Cliente está inativo e não pode fazer avaliações");
        }

        return cliente;
    }

    private Usuario validarBarbeiro(java.util.UUID barbeiroId) {
        Usuario barbeiro = usuarioService.findById(barbeiroId)
            .orElseThrow(() -> new UsuarioNotFoundException(barbeiroId));

        if (!barbeiro.getAtivo()) {
            throw new BusinessRuleException("Barbeiro está inativo");
        }

        if (!TipoUsuario.BARBEIRO.equals(barbeiro.getTipoUsuario())) {
            throw new BusinessRuleException("Usuário não é um barbeiro");
        }

        return barbeiro;
    }

    private Agendamento validarAgendamento(java.util.UUID agendamentoId, Usuario cliente, Usuario barbeiro) {
        Agendamento agendamento = agendamentoService.findById(agendamentoId)
            .orElseThrow(() -> new AgendamentoNotFoundException(agendamentoId));

        // Verificar se o agendamento pertence ao cliente
        if (!agendamento.getCliente().getId().equals(cliente.getId())) {
            throw new BusinessRuleException("Agendamento não pertence ao cliente informado");
        }

        // Verificar se o agendamento é do barbeiro informado
        if (!agendamento.getBarbeiro().getId().equals(barbeiro.getId())) {
            throw new BusinessRuleException("Agendamento não pertence ao barbeiro informado");
        }

        // Verificar se o agendamento foi concluído
        if (!"CONCLUIDO".equals(agendamento.getStatus().name())) {
            throw new BusinessRuleException("Só é possível avaliar agendamentos concluídos");
        }

        return agendamento;
    }

    private void validarAvaliacaoDuplicada(java.util.UUID agendamentoId) {
        boolean exists = avaliacaoBarbeiroService.existsByAgendamentoId(agendamentoId);

        if (exists) {
            throw new DuplicateResourceException(
                "Já existe uma avaliação para este agendamento"
            );
        }
    }
}