package com.fastcut.dtos.requests;

import com.fastcut.enums.StatusAgendamento;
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
public class AtualizarAgendamentoRequest {

    private UUID barbeiroId;

    private UUID servicoId;

    @Future(message = "Data e hora do agendamento devem ser no futuro")
    private LocalDateTime dataHoraAgendamento;



    private StatusAgendamento status;

    @Size(max = 500, message = "Observações devem ter no máximo 500 caracteres")
    private String observacoes;
}