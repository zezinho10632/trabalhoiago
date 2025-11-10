package com.fastcut.dtos.requests;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CriarAgendamentoRequest {

    @NotNull(message = "Cliente é obrigatório")
    private UUID clienteId;

    @NotNull(message = "Barbeiro é obrigatório")
    private UUID barbeiroId;

    @NotNull(message = "Barbearia é obrigatória")
    private UUID barbeariaId;

    @NotNull(message = "Serviço é obrigatório")
    private UUID servicoId;

    @NotNull(message = "Data e hora do agendamento são obrigatórias")
    @Future(message = "Data e hora do agendamento devem ser no futuro")
    private LocalDateTime dataHoraAgendamento;



    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    private String observacoes;
}