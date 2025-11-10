package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando uma barbearia não é encontrada.
 */
public class BarbeariaNotFoundException extends ResourceNotFoundException {

    public BarbeariaNotFoundException(UUID id) {
        super("Barbearia", id);
    }

    public BarbeariaNotFoundException(String nome) {
        super("Barbearia", "nome", nome);
    }
}