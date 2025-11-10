package com.fastcut.usecases.agendamento;

import com.fastcut.entities.Agendamento;
import com.fastcut.exceptions.AgendamentoNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AgendamentoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class DeletarAgendamentoUseCase {

    private final AgendamentoService agendamentoService;

    public DeletarAgendamentoUseCase(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @Transactional
    public void execute(UUID id) {
        // Verificar se o agendamento existe
        Agendamento agendamento = agendamentoService.findById(id)
            .orElseThrow(() -> new AgendamentoNotFoundException(id));

        // Validar se o agendamento pode ser deletado
        validarPodeDeletar(agendamento);

        // Deletar usando o service existente
        agendamentoService.delete(id);
    }

    private void validarPodeDeletar(Agendamento agendamento) {
        String status = agendamento.getStatus().name();

        // Não permitir deletar agendamentos em andamento ou concluídos
        if ("EM_ANDAMENTO".equals(status)) {
            throw new BusinessRuleException(
                "Não é possível deletar um agendamento que está em andamento. " +
                "Finalize o agendamento antes de deletá-lo"
            );
        }

        if ("CONCLUIDO".equals(status)) {
            throw new BusinessRuleException(
                "Não é possível deletar um agendamento concluído. " +
                "Agendamentos concluídos devem ser mantidos para histórico"
            );
        }

        // Agendamentos AGENDADO, CONFIRMADO e CANCELADO podem ser deletados
        // CANCELADO pode ser deletado para limpeza de dados
        // AGENDADO e CONFIRMADO podem ser deletados (equivale a cancelamento definitivo)
    }
}