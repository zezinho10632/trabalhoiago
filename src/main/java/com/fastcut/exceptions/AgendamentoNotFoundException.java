package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando um agendamento não é encontrado.
 */
public class AgendamentoNotFoundException extends ResourceNotFoundException {

    public AgendamentoNotFoundException(UUID id) {
        super("Agendamento", id);
    }

    public AgendamentoNotFoundException(String message) {
        super(message);
    }
}