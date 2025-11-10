package com.fastcut.exceptions;

/**
 * Exception lançada quando uma regra de negócio é violada.
 * Utilizada para validações específicas do domínio da aplicação.
 */
public class BusinessRuleException extends FastCutException {

    public BusinessRuleException(String message) {
        super(message);
    }

    public BusinessRuleException(String message, Throwable cause) {
        super(message, cause);
    }

    public BusinessRuleException(String message, String errorCode) {
        super(message, errorCode);
    }
}