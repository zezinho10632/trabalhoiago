package com.fastcut.usecases.barbearia;

import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.enums.StatusAgendamento;
import com.fastcut.services.BarbeariaService;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.services.ServicoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class DeletarBarbeariaUseCase {

    private final BarbeariaService barbeariaService;
    private final AgendamentoService agendamentoService;
    private final ServicoService servicoService;
    private final BarbeiroBarbeariaService barbeiroBarbeariaService;

    public DeletarBarbeariaUseCase(BarbeariaService barbeariaService, AgendamentoService agendamentoService, 
                                  ServicoService servicoService, BarbeiroBarbeariaService barbeiroBarbeariaService) {
        this.barbeariaService = barbeariaService;
        this.agendamentoService = agendamentoService;
        this.servicoService = servicoService;
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
    }

    @Transactional
    public void execute(UUID id) {
        // Verificar se a barbearia existe
        barbeariaService.findById(id)
            .orElseThrow(() -> new BarbeariaNotFoundException(id));

        // Validar se a barbearia pode ser deletada
        validarPodeDeletar(id);

        // Deletar usando o service existente
        barbeariaService.delete(id);
    }

    private void validarPodeDeletar(UUID barbeariaId) {
        // Verificar se existem agendamentos ativos
        boolean temAgendamentosAtivos = agendamentoService.existsByBarbeariaIdAndStatusIn(
            barbeariaId, 
            java.util.Arrays.asList(StatusAgendamento.AGENDADO, StatusAgendamento.CONFIRMADO, StatusAgendamento.EM_ANDAMENTO)
        );

        if (temAgendamentosAtivos) {
            throw new BusinessRuleException(
                "Não é possível deletar a barbearia pois existem agendamentos ativos"
            );
        }

        // Verificar se existem serviços ativos
        boolean temServicosAtivos = servicoService.existsByBarbeariaIdAndAtivoTrue(barbeariaId);

        if (temServicosAtivos) {
            throw new BusinessRuleException(
                "Não é possível deletar a barbearia pois existem serviços ativos. " +
                "Desative todos os serviços antes de deletar a barbearia"
            );
        }

        // Verificar se existem barbeiros ativos vinculados
        boolean temBarbeirosAtivos = barbeiroBarbeariaService.existsByBarbeariaIdAndAtivoTrue(barbeariaId);

        if (temBarbeirosAtivos) {
            throw new BusinessRuleException(
                "Não é possível deletar a barbearia pois existem barbeiros ativos vinculados. " +
                "Desative todos os vínculos antes de deletar a barbearia"
            );
        }
    }
}