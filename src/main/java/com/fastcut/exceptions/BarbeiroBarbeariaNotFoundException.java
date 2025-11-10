package com.fastcut.exceptions;

import java.util.UUID;

public class BarbeiroBarbeariaNotFoundException extends FastCutException {
    
    public BarbeiroBarbeariaNotFoundException(UUID id) {
        super(String.format("Vinculação barbeiro-barbearia com ID %s não encontrada", id));
    }
    
    public BarbeiroBarbeariaNotFoundException(String message) {
        super(message);
    }
}