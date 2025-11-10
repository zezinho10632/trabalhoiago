package com.fastcut.exceptions;

/**
 * Exception lançada quando um recurso solicitado não é encontrado no sistema.
 * Utilizada para entidades como Barbearia, Usuario, Agendamento, etc.
 */
public class ResourceNotFoundException extends FastCutException {

    public ResourceNotFoundException(String resourceName, Object id) {
        super(String.format("%s com ID '%s' não foi encontrado(a)", resourceName, id));
    }

    public ResourceNotFoundException(String resourceName, String field, Object value) {
        super(String.format("%s com %s '%s' não foi encontrado(a)", resourceName, field, value));
    }

    public ResourceNotFoundException(String message) {
        super(message);
    }
}