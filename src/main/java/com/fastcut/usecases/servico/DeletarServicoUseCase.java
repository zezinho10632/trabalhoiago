package com.fastcut.usecases.servico;

import com.fastcut.enums.StatusAgendamento;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.exceptions.ServicoNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.ServicoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class DeletarServicoUseCase {

    private final AgendamentoService agendamentoService;
    private final ServicoService servicoService;

    public DeletarServicoUseCase(AgendamentoService agendamentoService, ServicoService servicoService) {
        this.agendamentoService = agendamentoService;
        this.servicoService = servicoService;
    }

    @Transactional
    public void execute(UUID id) {
        // Verificar se o serviço existe
        servicoService.findById(id)
            .orElseThrow(() -> new ServicoNotFoundException(id));

        // Validar se o serviço pode ser deletado
        validarPodeDeletar(id);

        // Deletar usando o service existente
        servicoService.delete(id);
    }

    private void validarPodeDeletar(UUID servicoId) {
        // Validar se não há agendamentos ativos para este serviço
        java.util.List<StatusAgendamento> statusAtivos = java.util.Arrays.asList(
            StatusAgendamento.AGENDADO, 
            StatusAgendamento.CONFIRMADO, 
            StatusAgendamento.EM_ANDAMENTO
        );
        boolean temAgendamentosAtivos = agendamentoService.existsByServicoIdAndStatusIn(servicoId, statusAtivos);

        if (temAgendamentosAtivos) {
            throw new BusinessRuleException(
                "Não é possível deletar o serviço pois existem agendamentos ativos. " +
                "Cancele ou conclua todos os agendamentos antes de deletar o serviço"
            );
        }
    }
}