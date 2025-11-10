package com.fastcut.usecases.avaliacao;

import com.fastcut.dtos.mappers.AvaliacaoBarbeariaMapper;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeariaResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.Usuario;
import com.fastcut.exceptions.AgendamentoNotFoundException;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.AvaliacaoBarbeariaService;
import com.fastcut.services.BarbeariaService;
import com.fastcut.services.UsuarioService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CriarAvaliacaoBarbeariaUseCase {

    private final AvaliacaoBarbeariaService avaliacaoBarbeariaService;
    private final UsuarioService usuarioService;
    private final BarbeariaService barbeariaService;
    private final AgendamentoService agendamentoService;
    private final AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper;

    public CriarAvaliacaoBarbeariaUseCase(AvaliacaoBarbeariaService avaliacaoBarbeariaService, UsuarioService usuarioService, 
                                         BarbeariaService barbeariaService, AgendamentoService agendamentoService, 
                                         AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper) {
        this.avaliacaoBarbeariaService = avaliacaoBarbeariaService;
        this.usuarioService = usuarioService;
        this.barbeariaService = barbeariaService;
        this.agendamentoService = agendamentoService;
        this.avaliacaoBarbeariaMapper = avaliacaoBarbeariaMapper;
    }

    @Transactional
    public AvaliacaoBarbeariaResponse execute(CriarAvaliacaoBarbeariaRequest request) {
        // Validar cliente
        Usuario cliente = validarCliente(request.getClienteId());

        // Validar barbearia
        Barbearia barbearia = validarBarbearia(request.getBarbeariaId());

        // Validar agendamento
        Agendamento agendamento = validarAgendamento(request.getAgendamentoId(), cliente, barbearia);

        // Validar se já existe avaliação para este agendamento
        validarAvaliacaoDuplicada(request.getAgendamentoId());

        // Converter DTO para entidade
        AvaliacaoBarbearia avaliacao = avaliacaoBarbeariaMapper.toEntity(request, cliente, barbearia, agendamento);

        // Salvar usando o service existente
        AvaliacaoBarbearia avaliacaoSalva = avaliacaoBarbeariaService.save(avaliacao);

        // Converter entidade para response
        return avaliacaoBarbeariaMapper.toResponse(avaliacaoSalva);
    }

    private Usuario validarCliente(java.util.UUID clienteId) {
        Usuario cliente = usuarioService.findById(clienteId)
            .orElseThrow(() -> new UsuarioNotFoundException(clienteId));

        if (!cliente.getAtivo()) {
            throw new BusinessRuleException("Cliente está inativo e não pode fazer avaliações");
        }

        return cliente;
    }

    private Barbearia validarBarbearia(java.util.UUID barbeariaId) {
        return barbeariaService.findById(barbeariaId)
            .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));
    }

    private Agendamento validarAgendamento(java.util.UUID agendamentoId, Usuario cliente, Barbearia barbearia) {
        Agendamento agendamento = agendamentoService.findById(agendamentoId)
            .orElseThrow(() -> new AgendamentoNotFoundException(agendamentoId));

        // Verificar se o agendamento pertence ao cliente
        if (!agendamento.getCliente().getId().equals(cliente.getId())) {
            throw new BusinessRuleException("Agendamento não pertence ao cliente informado");
        }

        // Verificar se o agendamento é da barbearia informada
        if (!agendamento.getServico().getBarbearia().getId().equals(barbearia.getId())) {
            throw new BusinessRuleException("Agendamento não pertence à barbearia informada");
        }

        // Verificar se o agendamento foi concluído
        if (!"CONCLUIDO".equals(agendamento.getStatus().name())) {
            throw new BusinessRuleException("Só é possível avaliar agendamentos concluídos");
        }

        return agendamento;
    }

    private void validarAvaliacaoDuplicada(java.util.UUID agendamentoId) {
        boolean exists = avaliacaoBarbeariaService.existsByAgendamentoId(agendamentoId);

        if (exists) {
            throw new DuplicateResourceException(
                "Já existe uma avaliação para este agendamento"
            );
        }
    }
}