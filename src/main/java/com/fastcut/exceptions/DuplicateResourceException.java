package com.fastcut.exceptions;

/**
 * Exception lançada quando há tentativa de criar um recurso que já existe.
 * Utilizada para violações de constraints de unicidade.
 */
public class DuplicateResourceException extends FastCutException {

    public DuplicateResourceException(String resourceName, String field, Object value) {
        super(String.format("%s com %s '%s' já existe no sistema", resourceName, field, value));
    }

    public DuplicateResourceException(String message) {
        super(message);
    }

    public DuplicateResourceException(String message, Throwable cause) {
        super(message, cause);
    }
}