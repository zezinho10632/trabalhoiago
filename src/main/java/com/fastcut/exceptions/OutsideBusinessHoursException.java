package com.fastcut.exceptions;

import com.fastcut.enums.DiaSemana;
import java.time.LocalTime;

/**
 * Exception lançada quando se tenta agendar fora do horário de funcionamento.
 */
public class OutsideBusinessHoursException extends BusinessRuleException {

    public OutsideBusinessHoursException(DiaSemana diaSemana, LocalTime horario) {
        super(String.format("Horário %s não está disponível para agendamentos na %s", horario, diaSemana.getDescricao()));
    }

    public OutsideBusinessHoursException(DiaSemana diaSemana) {
        super(String.format("A barbearia não funciona na %s", diaSemana.getDescricao()));
    }

    public OutsideBusinessHoursException(String message) {
        super(message);
    }
}