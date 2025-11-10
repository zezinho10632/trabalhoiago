package com.fastcut.enums;

import lombok.Getter;

@Getter
public enum StatusAgendamento {
    AGENDADO("agendado"),
    CONFIRMADO("confirmado"),
    EM_ANDAMENTO("em_andamento"),
    CONCLUIDO("concluido"),
    CANCELADO("cancelado"),
    NAO_COMPARECEU("nao_compareceu");

    private final String valor;

    StatusAgendamento(String valor) {
        this.valor = valor;
    }

    public static StatusAgendamento fromString(String valor) {
        for (StatusAgendamento status : StatusAgendamento.values()) {
            if (status.valor.equalsIgnoreCase(valor)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Status de agendamento inválido: " + valor);
    }
}