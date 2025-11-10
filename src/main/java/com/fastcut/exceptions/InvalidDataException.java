package com.fastcut.exceptions;

/**
 * Exception lançada quando dados inválidos são fornecidos.
 * Utilizada para validações de formato, tipo ou estrutura de dados.
 */
public class InvalidDataException extends FastCutException {

    public InvalidDataException(String field, Object value, String reason) {
        super(String.format("Valor inválido para o campo '%s': '%s'. %s", field, value, reason));
    }

    public InvalidDataException(String message) {
        super(message);
    }

    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}