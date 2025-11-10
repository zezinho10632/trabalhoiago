package com.fastcut.dtos.mappers;

import com.fastcut.dtos.responses.FotoBarbeariaResponse;
import com.fastcut.entities.FotoBarbearia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FotoBarbeariaMapper {

    @Autowired
    private BarbeariaMapper barbeariaMapper;

    public FotoBarbeariaResponse toResponse(FotoBarbearia foto) {
        if (foto == null) {
            return null;
        }

        return FotoBarbeariaResponse.builder()
                .id(foto.getId())
                .barbearia(barbeariaMapper.toResponse(foto.getBarbearia()))
                .urlFoto(foto.getUrlFoto())
                .descricao(foto.getDescricao())
                .fotoPrincipal(foto.getFotoPrincipal())
                .dataCriacao(foto.getDataCriacao())
                .build();
    }
}