package com.fastcut.exceptions;

import com.fastcut.enums.TipoUsuario;
import java.util.UUID;

/**
 * Exception lançada quando um usuário não tem permissão para realizar uma operação.
 */
public class AccessDeniedException extends FastCutException {

    public AccessDeniedException(UUID usuarioId, String operacao) {
        super(String.format("Usuário '%s' não tem permissão para realizar a operação: %s", usuarioId, operacao));
    }

    public AccessDeniedException(TipoUsuario tipoUsuario, String operacao) {
        super(String.format("Usuários do tipo '%s' não têm permissão para realizar a operação: %s", tipoUsuario, operacao));
    }

    public AccessDeniedException(String message) {
        super(message);
    }

    public AccessDeniedException(String message, Throwable cause) {
        super(message, cause);
    }
}