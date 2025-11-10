package com.fastcut.exceptions;

/**
 * Exception base para todas as exceptions personalizadas do sistema FastCut.
 * Segue o princípio de responsabilidade única (SRP) fornecendo uma base comum
 * para todas as exceptions do domínio.
 */
public abstract class FastCutException extends RuntimeException {

    private final String errorCode;

    protected FastCutException(String message) {
        super(message);
        this.errorCode = this.getClass().getSimpleName().toUpperCase();
    }

    protected FastCutException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = this.getClass().getSimpleName().toUpperCase();
    }

    protected FastCutException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    protected FastCutException(String message, String errorCode, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }

    @Override
    public String toString() {
        return String.format("%s [%s]: %s", 
            this.getClass().getSimpleName(), 
            errorCode, 
            getMessage());
    }
}