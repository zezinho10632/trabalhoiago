package com.fastcut.exceptions;

import java.util.UUID;

public class AvaliacaoBarbeariaNotFoundException extends FastCutException {
    
    public AvaliacaoBarbeariaNotFoundException(UUID id) {
        super(String.format("Avaliação de barbearia com ID %s não encontrada", id));
    }
    
    public AvaliacaoBarbeariaNotFoundException(String message) {
        super(message);
    }
}