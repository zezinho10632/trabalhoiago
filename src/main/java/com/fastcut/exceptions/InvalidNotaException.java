package com.fastcut.exceptions;

/**
 * Exception lançada quando uma nota de avaliação está fora do intervalo válido.
 */
public class InvalidNotaException extends InvalidDataException {

    public InvalidNotaException(Integer nota) {
        super("nota", nota.toString(), "A nota deve estar entre 1 e 5");
    }

    public InvalidNotaException(String message) {
        super(message);
    }
}