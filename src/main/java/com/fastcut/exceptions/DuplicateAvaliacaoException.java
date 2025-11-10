package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception lançada quando um cliente tenta avaliar o mesmo agendamento mais de uma vez.
 */
public class DuplicateAvaliacaoException extends BusinessRuleException {

    public DuplicateAvaliacaoException(UUID clienteId, UUID agendamentoId) {
        super(String.format("Cliente '%s' já avaliou o agendamento '%s'", clienteId, agendamentoId));
    }

    public DuplicateAvaliacaoException(String message) {
        super(message);
    }
}