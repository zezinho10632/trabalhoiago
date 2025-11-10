package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception lançada quando um usuário inativo tenta realizar operações no sistema.
 */
public class UsuarioInactiveException extends FastCutException {

    public UsuarioInactiveException(UUID usuarioId) {
        super(String.format("Usuário com ID '%s' está inativo", usuarioId));
    }

    public UsuarioInactiveException(String email) {
        super(String.format("Usuário com email '%s' está inativo", email));
    }
}