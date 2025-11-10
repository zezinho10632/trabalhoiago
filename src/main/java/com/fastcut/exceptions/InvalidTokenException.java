package com.fastcut.exceptions;

/**
 * Exception lançada quando um token de autenticação é inválido ou expirado.
 */
public class InvalidTokenException extends FastCutException {

    public InvalidTokenException() {
        super("Token de autenticação inválido ou expirado");
    }

    public InvalidTokenException(String message) {
        super(message);
    }

    public InvalidTokenException(String message, Throwable cause) {
        super(message, cause);
    }
}