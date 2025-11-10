package com.fastcut.dtos.responses;

import com.fastcut.enums.TipoUsuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    private String tipo;
    private UUID usuarioId;
    private String nome;
    private String email;
    private TipoUsuario tipoUsuario;
    private Long expiresIn;
    private String refreshToken;
    private Long refreshExpiresIn;
}