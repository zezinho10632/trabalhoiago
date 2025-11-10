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
public class BarbeiroBarbeariaResponse {

    private UUID id;
    private UsuarioResponse barbeiro;
    private BarbeariaResponse barbearia;
    private Boolean ativo;
    private LocalDateTime dataCriacao;
}