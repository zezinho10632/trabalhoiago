package com.fastcut.exceptions;

/**
 * Exception lançada quando se tenta cadastrar um usuário com email já existente.
 */
public class EmailAlreadyExistsException extends DuplicateResourceException {

    public EmailAlreadyExistsException(String email) {
        super("Usuário", "email", email);
    }
}