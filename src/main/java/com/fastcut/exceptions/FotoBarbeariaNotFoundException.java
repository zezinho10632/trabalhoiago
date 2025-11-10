package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando uma foto de barbearia não é encontrada.
 */
public class FotoBarbeariaNotFoundException extends ResourceNotFoundException {

    public FotoBarbeariaNotFoundException(UUID id) {
        super("Foto de barbearia", id);
    }

    public FotoBarbeariaNotFoundException(String message) {
        super(message);
    }
}