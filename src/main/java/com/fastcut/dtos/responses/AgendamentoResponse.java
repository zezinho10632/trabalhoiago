package com.fastcut.dtos.responses;

import com.fastcut.enums.StatusAgendamento;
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
public class AgendamentoResponse {

    private UUID id;
    private UsuarioResponse cliente;
    private UsuarioResponse barbeiro;
    private BarbeariaResponse barbearia;
    private ServicoResponse servico;
    private LocalDateTime dataHoraAgendamento;
    private BigDecimal preco;
    private String precoFormatado;
    private StatusAgendamento status;
    private String statusFormatado;
    private String observacoes;
    private Boolean ativo;
    private Boolean podeSerCancelado;
    private Boolean podeSerConfirmado;
    private Boolean podeIniciar;
    private Boolean podeConcluir;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}