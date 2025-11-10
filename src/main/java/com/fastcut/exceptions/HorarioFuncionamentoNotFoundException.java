package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando um horário de funcionamento não é encontrado.
 */
public class HorarioFuncionamentoNotFoundException extends ResourceNotFoundException {

    public HorarioFuncionamentoNotFoundException(UUID id) {
        super("Horário de Funcionamento", id);
    }

    public HorarioFuncionamentoNotFoundException(String message) {
        super(message);
    }
}