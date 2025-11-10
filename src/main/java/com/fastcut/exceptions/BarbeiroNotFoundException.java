package com.fastcut.exceptions;

import java.util.UUID;

public class BarbeiroNotFoundException extends FastCutException {
    
    public BarbeiroNotFoundException(UUID id) {
        super(String.format("Barbeiro com ID %s não encontrado", id));
    }
    
    public BarbeiroNotFoundException(String message) {
        super(message);
    }
}