package com.fastcut.exceptions;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Exception lançada quando há conflito de horários em agendamentos.
 */
public class AgendamentoConflictException extends BusinessRuleException {

    public AgendamentoConflictException(LocalDate data, LocalTime horario) {
        super(String.format("Já existe um agendamento para a data %s às %s", data, horario));
    }

    public AgendamentoConflictException(String message) {
        super(message);
    }

    public AgendamentoConflictException(String message, String errorCode) {
        super(message, errorCode);
    }
}