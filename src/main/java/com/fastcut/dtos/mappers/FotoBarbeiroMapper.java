package com.fastcut.dtos.mappers;

import com.fastcut.dtos.responses.FotoBarbeiroResponse;
import com.fastcut.entities.FotoBarbeiro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FotoBarbeiroMapper {

    @Autowired
    private UsuarioMapper usuarioMapper;

    public FotoBarbeiroResponse toResponse(FotoBarbeiro foto) {
        if (foto == null) {
            return null;
        }

        return FotoBarbeiroResponse.builder()
                .id(foto.getId())
                .barbeiro(usuarioMapper.toResponse(foto.getBarbeiro()))
                .urlFoto(foto.getUrlFoto())
                .descricao(foto.getDescricao())
                .fotoPrincipal(foto.getFotoPrincipal())
                .dataCriacao(foto.getDataCriacao())
                .build();
    }
}