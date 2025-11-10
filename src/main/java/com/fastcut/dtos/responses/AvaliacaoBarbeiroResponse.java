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
public class AvaliacaoBarbeiroResponse {

    private UUID id;
    private UsuarioResponse cliente;
    private UsuarioResponse barbeiro;
    private AgendamentoResponse agendamento;
    private Integer nota;
    private String notaFormatada;
    private String comentario;
    private Boolean temComentario;
    private Boolean notaPositiva;
    private Boolean notaNegativa;
    private Boolean notaNeutra;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}