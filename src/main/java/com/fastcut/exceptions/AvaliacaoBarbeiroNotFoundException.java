package com.fastcut.exceptions;

import java.util.UUID;

public class AvaliacaoBarbeiroNotFoundException extends FastCutException {
    
    public AvaliacaoBarbeiroNotFoundException(UUID id) {
        super(String.format("Avaliação de barbeiro com ID %s não encontrada", id));
    }
    
    public AvaliacaoBarbeiroNotFoundException(String message) {
        super(message);
    }
}