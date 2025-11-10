package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando um serviço não é encontrado.
 */
public class ServicoNotFoundException extends ResourceNotFoundException {

    public ServicoNotFoundException(UUID id) {
        super("Serviço", id);
    }

    public ServicoNotFoundException(String nome) {
        super("Serviço", "nome", nome);
    }
}