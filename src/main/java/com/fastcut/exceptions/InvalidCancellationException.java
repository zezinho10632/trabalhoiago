package com.fastcut.exceptions;

import com.fastcut.enums.StatusAgendamento;
import java.util.UUID;

/**
 * Exception lançada quando se tenta cancelar um agendamento que não pode ser cancelado.
 */
public class InvalidCancellationException extends BusinessRuleException {

    public InvalidCancellationException(UUID agendamentoId, StatusAgendamento statusAtual) {
        super(String.format("Não é possível cancelar o agendamento '%s' com status '%s'", agendamentoId, statusAtual));
    }

    public InvalidCancellationException(String message) {
        super(message);
    }
}