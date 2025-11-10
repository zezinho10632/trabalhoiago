package com.fastcut.exceptions;

/**
 * Exception lançada quando as credenciais de login são inválidas.
 */
public class InvalidCredentialsException extends FastCutException {

    public InvalidCredentialsException() {
        super("Email ou senha inválidos");
    }

    public InvalidCredentialsException(String message) {
        super(message);
    }

    public InvalidCredentialsException(String message, Throwable cause) {
        super(message, cause);
    }
}