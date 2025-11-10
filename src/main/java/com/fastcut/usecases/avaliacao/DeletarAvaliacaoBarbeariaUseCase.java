package com.fastcut.usecases.avaliacao;

import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.exceptions.AvaliacaoBarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AvaliacaoBarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class DeletarAvaliacaoBarbeariaUseCase {

    private final AvaliacaoBarbeariaService avaliacaoBarbeariaService;

    public DeletarAvaliacaoBarbeariaUseCase(AvaliacaoBarbeariaService avaliacaoBarbeariaService) {
        this.avaliacaoBarbeariaService = avaliacaoBarbeariaService;
    }

    @Transactional
    public void execute(UUID id) {
        // Verificar se a avaliação existe
        AvaliacaoBarbearia avaliacao = avaliacaoBarbeariaService.findById(id)
            .orElseThrow(() -> new AvaliacaoBarbeariaNotFoundException(id));

        // Validar se pode ser deletada
        validarPodeDeletar(avaliacao);

        // Deletar usando o service existente
        avaliacaoBarbeariaService.delete(id);
    }

    private void validarPodeDeletar(AvaliacaoBarbearia avaliacao) {
        // Verificar se não passou muito tempo desde a criação (ex: 1 hora para deletar)
        LocalDateTime limiteTempo = avaliacao.getDataCriacao().plusHours(1);
        
        if (LocalDateTime.now().isAfter(limiteTempo)) {
            throw new BusinessRuleException(
                "Não é possível deletar avaliações após 1 hora da criação. " +
                "Para correções, utilize a funcionalidade de atualização"
            );
        }

        // Verificar se o cliente ainda está ativo
        if (!avaliacao.getCliente().getAtivo()) {
            throw new BusinessRuleException("Cliente está inativo e não pode deletar avaliações");
        }
    }
}