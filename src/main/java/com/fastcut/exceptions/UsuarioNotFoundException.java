package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception específica para quando um usuário não é encontrado.
 */
public class UsuarioNotFoundException extends ResourceNotFoundException {

    public UsuarioNotFoundException(UUID id) {
        super("Usuário", id);
    }

    public UsuarioNotFoundException(String email) {
        super("Usuário", "email", email);
    }
}