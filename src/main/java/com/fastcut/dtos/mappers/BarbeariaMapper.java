package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarBarbeariaRequest;
import com.fastcut.dtos.requests.CriarBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeariaResponse;
import com.fastcut.entities.Barbearia;
import org.springframework.stereotype.Component;

@Component
public class BarbeariaMapper {

    public Barbearia toEntity(CriarBarbeariaRequest request) {
        if (request == null) {
            return null;
        }

        return Barbearia.builder()
                .nome(request.getNome())
                .descricao(request.getDescricao())
                .endereco(request.getEndereco())
                .cidade(request.getCidade())
                .estado(request.getEstado())
                .cep(request.getCep())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .telefone(request.getTelefone())
                .ativa(true)
                .build();
    }

    public void updateEntity(Barbearia barbearia, AtualizarBarbeariaRequest request) {
        if (request == null || barbearia == null) {
            return;
        }

        if (request.getNome() != null) {
            barbearia.setNome(request.getNome());
        }
        if (request.getDescricao() != null) {
            barbearia.setDescricao(request.getDescricao());
        }
        if (request.getEndereco() != null) {
            barbearia.setEndereco(request.getEndereco());
        }
        if (request.getCidade() != null) {
            barbearia.setCidade(request.getCidade());
        }
        if (request.getEstado() != null) {
            barbearia.setEstado(request.getEstado());
        }
        if (request.getCep() != null) {
            barbearia.setCep(request.getCep());
        }
        if (request.getLatitude() != null) {
            barbearia.setLatitude(request.getLatitude());
        }
        if (request.getLongitude() != null) {
            barbearia.setLongitude(request.getLongitude());
        }
        if (request.getTelefone() != null) {
            barbearia.setTelefone(request.getTelefone());
        }
        if (request.getAtiva() != null) {
            barbearia.setAtiva(request.getAtiva());
        }
    }

    public BarbeariaResponse toResponse(Barbearia barbearia) {
        if (barbearia == null) {
            return null;
        }

        return BarbeariaResponse.builder()
                .id(barbearia.getId())
                .nome(barbearia.getNome())
                .descricao(barbearia.getDescricao())
                .endereco(barbearia.getEndereco())
                .cidade(barbearia.getCidade())
                .estado(barbearia.getEstado())
                .cep(barbearia.getCep())
                .enderecoCompleto(barbearia.getEnderecoCompleto())
                .latitude(barbearia.getLatitude())
                .longitude(barbearia.getLongitude())
                .temLocalizacao(barbearia.temLocalizacao())
                .telefone(barbearia.getTelefone())
                .avaliacaoMedia(barbearia.getAvaliacaoMedia())
                .totalAvaliacoes(barbearia.getTotalAvaliacoes())
                .temAvaliacoes(barbearia.temAvaliacoes())
                .ativa(barbearia.getAtiva())
                .dataCriacao(barbearia.getDataCriacao())
                .dataAtualizacao(barbearia.getDataAtualizacao())
                .build();
    }
}