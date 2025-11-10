package com.fastcut.dtos.responses;

import com.fastcut.enums.TipoUsuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponse {

    private UUID id;
    private String nome;
    private String sobrenome;
    private String nomeCompleto;
    private String telefone;
    private String email;
    private String fotoPerfil;
    private TipoUsuario tipoUsuario;
    private Boolean ativo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}