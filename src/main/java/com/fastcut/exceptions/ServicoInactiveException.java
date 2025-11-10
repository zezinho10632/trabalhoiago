package com.fastcut.exceptions;

import java.util.UUID;

/**
 * Exception lançada quando se tenta agendar um serviço inativo.
 */
public class ServicoInactiveException extends BusinessRuleException {

    public ServicoInactiveException(UUID servicoId) {
        super(String.format("O serviço com ID '%s' está inativo e não pode ser agendado", servicoId));
    }

    public ServicoInactiveException(String nomeServico) {
        super(String.format("O serviço '%s' está inativo e não pode ser agendado", nomeServico));
    }
}