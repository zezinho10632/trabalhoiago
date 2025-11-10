package com.fastcut.usecases.barbeirobarbearia;

import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.exceptions.BarbeiroBarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.AvaliacaoBarbeiroService;
import com.fastcut.services.BarbeiroBarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class DeletarBarbeiroBarbeariaUseCase {

    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final AgendamentoService agendamentoService;
    private final AvaliacaoBarbeiroService avaliacaoBarbeiroService;

    public DeletarBarbeiroBarbeariaUseCase(BarbeiroBarbeariaService barbeiroBarbeariaService, AgendamentoService agendamentoService, 
                                          AvaliacaoBarbeiroService avaliacaoBarbeiroService) {
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.agendamentoService = agendamentoService;
        this.avaliacaoBarbeiroService = avaliacaoBarbeiroService;
    }

    @Transactional
    public void execute(UUID id) {
        // Verificar se a vinculação existe
        BarbeiroBarbearia barbeiroBarbearia = barbeiroBarbeariaService.findById(id)
            .orElseThrow(() -> new BarbeiroBarbeariaNotFoundException(id));

        // Validar se pode ser deletada
        validarPodeDeletar(barbeiroBarbearia);

        // Deletar usando o service existente
        barbeiroBarbeariaService.delete(id);
    }

    private void validarPodeDeletar(BarbeiroBarbearia barbeiroBarbearia) {
        UUID barbeiroId = barbeiroBarbearia.getBarbeiro().getId();

        // Verificar se existem agendamentos (qualquer status) para manter histórico
        boolean temAgendamentos = agendamentoService.existsByBarbeiroId(barbeiroId);

        if (temAgendamentos) {
            throw new BusinessRuleException(
                "Não é possível deletar a vinculação pois existem agendamentos associados ao barbeiro. " +
                "Para manter o histórico, desative a vinculação ao invés de deletá-la"
            );
        }

        // Verificar se existem avaliações para manter histórico
        boolean temAvaliacoes = avaliacaoBarbeiroService.existsByBarbeiroId(barbeiroId);

        if (temAvaliacoes) {
            throw new BusinessRuleException(
                "Não é possível deletar a vinculação pois existem avaliações associadas ao barbeiro. " +
                "Para manter o histórico, desative a vinculação ao invés de deletá-la"
            );
        }
    }
}