package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarServicoRequest;
import com.fastcut.dtos.requests.CriarServicoRequest;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Servico;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {

    public Servico toEntity(CriarServicoRequest request) {
        if (request == null) {
            return null;
        }

        return Servico.builder()
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .preco(request.getPreco())
                .duracaoMinutos(request.getDuracaoMinutos())
                .ativo(true)
                .build();
    }

    public void updateEntity(Servico servico, AtualizarServicoRequest request) {
        if (request == null || servico == null) {
            return;
        }

        if (request.getNome() != null) {
            servico.setNome(request.getNome());
        }
        if (request.getDescricao() != null) {
            servico.setDescricao(request.getDescricao());
        }
        if (request.getPreco() != null) {
            servico.setPreco(request.getPreco());
        }
        if (request.getDuracaoMinutos() != null) {
            servico.setDuracaoMinutos(request.getDuracaoMinutos());
        }
        if (request.getAtivo() != null) {
            servico.setAtivo(request.getAtivo());
        }
    }

    public ServicoResponse toResponse(Servico servico) {
        if (servico == null) {
            return null;
        }

        return ServicoResponse.builder()
                .id(servico.getId())
                .nome(servico.getNome())
                .descricao(servico.getDescricao())
                .imagemUrl(servico.getImagemUrl())
                .preco(servico.getPreco())
                .precoFormatado(formatarPreco(servico.getPreco()))
                .duracaoMinutos(servico.getDuracaoMinutos())
                .duracaoFormatada(servico.getDuracaoFormatada())
                .ativo(servico.getAtivo())
                .dataCriacao(servico.getDataCriacao())
                .dataAtualizacao(servico.getDataAtualizacao())
                .build();
    }

    private String formatarPreco(BigDecimal preco) {
        if (preco == null) {
            return "R$ 0,00";
        }
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return formatter.format(preco);
    }
}