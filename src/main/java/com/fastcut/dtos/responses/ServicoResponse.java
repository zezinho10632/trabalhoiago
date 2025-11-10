package com.fastcut.dtos.responses;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoResponse {

    private UUID id;
    private String nome;
    private String descricao;
    private String imagemUrl;
    private BigDecimal preco;
    private String precoFormatado;
    private Integer duracaoMinutos;
    private String duracaoFormatada;
    private Boolean ativo;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}