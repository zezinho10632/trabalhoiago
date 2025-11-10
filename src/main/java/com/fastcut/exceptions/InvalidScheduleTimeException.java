package com.fastcut.exceptions;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Exception lançada quando um horário de agendamento é inválido.
 */
public class InvalidScheduleTimeException extends BusinessRuleException {

    public InvalidScheduleTimeException(LocalDate data, LocalTime horario) {
        super(String.format("Horário inválido para agendamento: %s às %s", data, horario));
    }

    public InvalidScheduleTimeException(String message) {
        super(message);
    }

    public InvalidScheduleTimeException(String message, String errorCode) {
        super(message, errorCode);
    }
}