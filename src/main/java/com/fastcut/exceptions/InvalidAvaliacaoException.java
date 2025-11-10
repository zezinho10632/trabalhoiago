package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception lançada quando se tenta avaliar um agendamento que não pode ser avaliado.
 */
public class InvalidAvaliacaoException extends BusinessRuleException {

    public InvalidAvaliacaoException(UUID agendamentoId, String motivo) {
        super(String.format("Não é possível avaliar o agendamento '%s': %s", agendamentoId, motivo));
    }

    public InvalidAvaliacaoException(String message) {
        super(message);
    }
}