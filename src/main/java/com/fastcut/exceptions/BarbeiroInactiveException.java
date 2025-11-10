package com.fastcut.exceptions;

import java.util.UUID;

public class BarbeiroInactiveException extends FastCutException {
    
    public BarbeiroInactiveException(UUID barbeiroId) {
        super(String.format("Barbeiro com ID %s está inativo", barbeiroId));
    }
    
    public BarbeiroInactiveException(String message) {
        super(message);
    }
}