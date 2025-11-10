package com.fastcut.exceptions;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Exception lançada quando se tenta agendar para uma data no passado.
 */
public class PastDateSchedulingException extends BusinessRuleException {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public PastDateSchedulingException(LocalDateTime dataHora) {
        super(String.format("Não é possível agendar para uma data no passado: %s", dataHora.format(FORMATTER)));
    }

    public PastDateSchedulingException(String message) {
        super(message);
    }
}