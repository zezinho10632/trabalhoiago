package com.fastcut.dtos.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriarBarbeiroBarbeariaRequest {

    @NotNull(message = "Barbeiro é obrigatório")
    private UUID barbeiroId;

    @NotNull(message = "Barbearia é obrigatória")
    private UUID barbeariaId;
}