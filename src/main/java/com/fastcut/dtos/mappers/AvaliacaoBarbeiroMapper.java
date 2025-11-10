package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeiroResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.AvaliacaoBarbeiro;
import com.fastcut.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AvaliacaoBarbeiroMapper {

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private AgendamentoMapper agendamentoMapper;

    public AvaliacaoBarbeiro toEntity(CriarAvaliacaoBarbeiroRequest request, Usuario cliente, 
                                     Usuario barbeiro, Agendamento agendamento) {
        if (request == null) {
            return null;
        }

        return AvaliacaoBarbeiro.builder()
                .cliente(cliente)
                .barbeiro(barbeiro)
                .agendamento(agendamento)
                .nota(request.getNota())
                .comentario(request.getComentario())
                .build();
    }

    public void updateEntity(AvaliacaoBarbeiro avaliacao, AtualizarAvaliacaoBarbeiroRequest request) {
        if (request == null || avaliacao == null) {
            return;
        }

        if (request.getNota() != null) {
            avaliacao.setNota(request.getNota());
        }
        if (request.getComentario() != null) {
            avaliacao.setComentario(request.getComentario());
        }
    }

    public AvaliacaoBarbeiroResponse toResponse(AvaliacaoBarbeiro avaliacao) {
        if (avaliacao == null) {
            return null;
        }

        return AvaliacaoBarbeiroResponse.builder()
                .id(avaliacao.getId())
                .cliente(usuarioMapper.toResponse(avaliacao.getCliente()))
                .barbeiro(usuarioMapper.toResponse(avaliacao.getBarbeiro()))
                .agendamento(avaliacao.getAgendamento() != null ? 
                    agendamentoMapper.toResponse(avaliacao.getAgendamento()) : null)
                .nota(avaliacao.getNota())
                .notaFormatada(avaliacao.getNotaFormatada())
                .comentario(avaliacao.getComentario())
                .temComentario(avaliacao.temComentario())
                .notaPositiva(avaliacao.isNotaPositiva())
                .notaNegativa(avaliacao.isNotaNegativa())
                .notaNeutra(avaliacao.isNotaNeutra())
                .dataCriacao(avaliacao.getDataCriacao())
                .dataAtualizacao(avaliacao.getDataAtualizacao())
                .build();
    }
}