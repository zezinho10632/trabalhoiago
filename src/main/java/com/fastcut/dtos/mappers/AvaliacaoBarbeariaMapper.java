package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeariaResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AvaliacaoBarbeariaMapper {

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private BarbeariaMapper barbeariaMapper;

    @Autowired
    private AgendamentoMapper agendamentoMapper;

    public AvaliacaoBarbearia toEntity(CriarAvaliacaoBarbeariaRequest request, Usuario cliente, 
                                      Barbearia barbearia, Agendamento agendamento) {
        if (request == null) {
            return null;
        }

        return AvaliacaoBarbearia.builder()
                .cliente(cliente)
                .barbearia(barbearia)
                .agendamento(agendamento)
                .nota(request.getNota())
                .comentario(request.getComentario())
                .build();
    }

    public void updateEntity(AvaliacaoBarbearia avaliacao, AtualizarAvaliacaoBarbeariaRequest request) {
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

    public AvaliacaoBarbeariaResponse toResponse(AvaliacaoBarbearia avaliacao) {
        if (avaliacao == null) {
            return null;
        }

        return AvaliacaoBarbeariaResponse.builder()
                .id(avaliacao.getId())
                .cliente(usuarioMapper.toResponse(avaliacao.getCliente()))
                .barbearia(barbeariaMapper.toResponse(avaliacao.getBarbearia()))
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