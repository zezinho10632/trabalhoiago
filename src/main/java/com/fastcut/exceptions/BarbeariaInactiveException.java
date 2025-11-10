package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception lançada quando se tenta realizar operações em uma barbearia inativa.
 */
public class BarbeariaInactiveException extends BusinessRuleException {

    public BarbeariaInactiveException(UUID barbeariaId) {
        super(String.format("A barbearia com ID '%s' está inativa e não pode receber agendamentos", barbeariaId));
    }

    public BarbeariaInactiveException(String nomeBarbearia) {
        super(String.format("A barbearia '%s' está inativa e não pode receber agendamentos", nomeBarbearia));
    }
}