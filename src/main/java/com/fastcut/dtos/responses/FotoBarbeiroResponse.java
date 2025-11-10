package com.fastcut.dtos.responses;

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
public class FotoBarbeiroResponse {
    private UUID id;
    private UsuarioResponse barbeiro;
    private String urlFoto;
    private String descricao;
    private Boolean fotoPrincipal;
    private LocalDateTime dataCriacao;
}