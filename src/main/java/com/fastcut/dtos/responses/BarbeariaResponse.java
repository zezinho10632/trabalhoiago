package com.fastcut.dtos.responses;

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
public class BarbeariaResponse {

    private UUID id;
    private String nome;
    private String descricao;
    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private String enderecoCompleto;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Boolean temLocalizacao;
    private String telefone;
    private BigDecimal avaliacaoMedia;
    private Integer totalAvaliacoes;
    private Boolean temAvaliacoes;
    private Boolean ativa;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}