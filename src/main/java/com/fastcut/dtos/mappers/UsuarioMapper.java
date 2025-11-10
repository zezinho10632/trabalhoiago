package com.fastcut.dtos.mappers;

import com.fastcut.dtos.requests.AtualizarUsuarioRequest;
import com.fastcut.dtos.requests.CriarUsuarioRequest;
import com.fastcut.dtos.responses.UsuarioResponse;
import com.fastcut.entities.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(CriarUsuarioRequest request) {
        if (request == null) {
            return null;
        }

        return Usuario.builder()
                .nome(request.getNome())
                .sobrenome(request.getSobrenome())
                .telefone(request.getTelefone())
                .email(request.getEmail())
                .senha(request.getSenha())
                .fotoPerfil(request.getFotoPerfil())
                .tipoUsuario(request.getTipoUsuario())
                .ativo(true)
                .build();
    }

    public void updateEntity(Usuario usuario, AtualizarUsuarioRequest request) {
        if (request == null || usuario == null) {
            return;
        }

        if (request.getNome() != null) {
            usuario.setNome(request.getNome());
        }
        if (request.getSobrenome() != null) {
            usuario.setSobrenome(request.getSobrenome());
        }
        if (request.getTelefone() != null) {
            usuario.setTelefone(request.getTelefone());
        }
        if (request.getEmail() != null) {
            usuario.setEmail(request.getEmail());
        }
        if (request.getSenha() != null) {
            usuario.setSenha(request.getSenha());
        }
        if (request.getFotoPerfil() != null) {
            usuario.setFotoPerfil(request.getFotoPerfil());
        }
        if (request.getAtivo() != null) {
            usuario.setAtivo(request.getAtivo());
        }
    }

    public UsuarioResponse toResponse(Usuario usuario) {
        if (usuario == null) {
            return null;
        }

        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nome(usuario.getNome())
                .sobrenome(usuario.getSobrenome())
                .nomeCompleto(usuario.getNomeCompleto())
                .telefone(usuario.getTelefone())
                .email(usuario.getEmail())
                .fotoPerfil(usuario.getFotoPerfil())
                .tipoUsuario(usuario.getTipoUsuario())
                .ativo(usuario.getAtivo())
                .dataCriacao(usuario.getDataCriacao())
                .dataAtualizacao(usuario.getDataAtualizacao())
                .build();
    }
}