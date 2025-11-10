package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarAgendamentoRequest;
import com.fastcut.dtos.requests.CriarAgendamentoRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.Servico;
import com.fastcut.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoMapper {

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private BarbeariaMapper barbeariaMapper;

    @Autowired
    private ServicoMapper servicoMapper;

    public Agendamento toEntity(CriarAgendamentoRequest request, Usuario cliente, Usuario barbeiro, 
                               Barbearia barbearia, Servico servico) {
        if (request == null) {
            return null;
        }

        return Agendamento.builder()
                .cliente(cliente)
                .barbeiro(barbeiro)
                .barbearia(barbearia)
                .servico(servico)
                .dataHoraAgendamento(request.getDataHoraAgendamento())
                .observacoes(request.getObservacoes())
                .build();
    }

    public void updateEntity(Agendamento agendamento, AtualizarAgendamentoRequest request, 
                           Usuario barbeiro, Servico servico) {
        if (request == null || agendamento == null) {
            return;
        }

        if (barbeiro != null) {
            agendamento.setBarbeiro(barbeiro);
        }
        if (servico != null) {
            agendamento.setServico(servico);
        }
        if (request.getDataHoraAgendamento() != null) {
            agendamento.setDataHoraAgendamento(request.getDataHoraAgendamento());
        }
        if (request.getStatus() != null) {
            agendamento.setStatus(request.getStatus());
        }
        if (request.getObservacoes() != null) {
            agendamento.setObservacoes(request.getObservacoes());
        }
    }

    public AgendamentoResponse toResponse(Agendamento agendamento) {
        if (agendamento == null) {
            return null;
        }

        return AgendamentoResponse.builder()
                .id(agendamento.getId())
                .cliente(usuarioMapper.toResponse(agendamento.getCliente()))
                .barbeiro(usuarioMapper.toResponse(agendamento.getBarbeiro()))
                .barbearia(barbeariaMapper.toResponse(agendamento.getBarbearia()))
                .servico(servicoMapper.toResponse(agendamento.getServico()))
                .dataHoraAgendamento(agendamento.getDataHoraAgendamento())
                .preco(agendamento.getServico() != null ? agendamento.getServico().getPreco() : null)
                .status(agendamento.getStatus())
                .statusFormatado(agendamento.getStatusFormatado())
                .observacoes(agendamento.getObservacoes())
                .ativo(agendamento.isAtivo())
                .podeSerCancelado(agendamento.podeSerCancelado())
                .podeSerConfirmado(agendamento.podeSerConfirmado())
                .podeIniciar(agendamento.podeIniciar())
                .podeConcluir(agendamento.podeConcluir())
                .dataCriacao(agendamento.getDataCriacao())
                .dataAtualizacao(agendamento.getDataAtualizacao())
                .build();
    }
}