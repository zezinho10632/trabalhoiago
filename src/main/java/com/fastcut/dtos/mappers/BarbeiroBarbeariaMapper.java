package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.requests.CriarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeiroBarbeariaResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BarbeiroBarbeariaMapper {

    @Autowired
    private UsuarioMapper usuarioMapper;

    @Autowired
    private BarbeariaMapper barbeariaMapper;

    public BarbeiroBarbearia toEntity(CriarBarbeiroBarbeariaRequest request, Usuario barbeiro, Barbearia barbearia) {
        if (request == null) {
            return null;
        }

        return BarbeiroBarbearia.builder()
                .barbeiro(barbeiro)
                .barbearia(barbearia)
                .ativo(true)
                .build();
    }

    public void updateEntity(BarbeiroBarbearia barbeiroBarbearia, AtualizarBarbeiroBarbeariaRequest request) {
        if (request == null || barbeiroBarbearia == null) {
            return;
        }

        if (request.getAtivo() != null) {
            barbeiroBarbearia.setAtivo(request.getAtivo());
        }
    }

    public BarbeiroBarbeariaResponse toResponse(BarbeiroBarbearia barbeiroBarbearia) {
        if (barbeiroBarbearia == null) {
            return null;
        }

        return BarbeiroBarbeariaResponse.builder()
                .id(barbeiroBarbearia.getId())
                .barbeiro(usuarioMapper.toResponse(barbeiroBarbearia.getBarbeiro()))
                .barbearia(barbeariaMapper.toResponse(barbeiroBarbearia.getBarbearia()))
                .ativo(barbeiroBarbearia.getAtivo())
                .dataCriacao(barbeiroBarbearia.getDataCriacao())
                .build();
    }
}