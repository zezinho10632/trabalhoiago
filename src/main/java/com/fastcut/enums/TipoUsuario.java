package com.fastcut.enums;

import lombok.Getter;

@Getter
public enum TipoUsuario {
    CLIENTE("cliente"),
    BARBEIRO("barbeiro"),
    ADMIN("admin");

    private final String valor;

    TipoUsuario(String valor) {
        this.valor = valor;
    }

    public static TipoUsuario fromString(String valor) {
        for (TipoUsuario tipo : TipoUsuario.values()) {
            if (tipo.valor.equalsIgnoreCase(valor)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Tipo de usuário inválido: " + valor);
    }
}