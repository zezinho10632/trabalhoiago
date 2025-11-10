package com.fastcut.exceptions;

import com.fastcut.enums.StatusAgendamento;
import java.util.UUID;

/**
 * Exception lançada quando se tenta realizar uma operação em um agendamento
 * que não está no status adequado para a operação.
 */
public class InvalidAgendamentoStatusException extends BusinessRuleException {

    public InvalidAgendamentoStatusException(UUID agendamentoId, StatusAgendamento statusAtual, StatusAgendamento statusEsperado) {
        super(String.format("Agendamento '%s' está no status '%s', mas deveria estar no status '%s' para esta operação", 
            agendamentoId, statusAtual, statusEsperado));
    }

    public InvalidAgendamentoStatusException(UUID agendamentoId, StatusAgendamento statusAtual) {
        super(String.format("Não é possível realizar esta operação no agendamento '%s' com status '%s'", 
            agendamentoId, statusAtual));
    }

    public InvalidAgendamentoStatusException(String message) {
        super(message);
    }
}