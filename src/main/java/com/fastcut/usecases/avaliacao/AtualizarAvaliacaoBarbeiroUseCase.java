package com.fastcut.usecases.avaliacao;

import com.fastcut.dtos.mappers.AvaliacaoBarbeiroMapper;
import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeiroResponse;
import com.fastcut.entities.AvaliacaoBarbeiro;
import com.fastcut.exceptions.AvaliacaoBarbeiroNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AvaliacaoBarbeiroService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class AtualizarAvaliacaoBarbeiroUseCase {

    private final AvaliacaoBarbeiroService avaliacaoBarbeiroService;
    private final AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper;

    public AtualizarAvaliacaoBarbeiroUseCase(AvaliacaoBarbeiroService avaliacaoBarbeiroService, AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper) {
        this.avaliacaoBarbeiroService = avaliacaoBarbeiroService;
        this.avaliacaoBarbeiroMapper = avaliacaoBarbeiroMapper;
    }

    @Transactional
    public AvaliacaoBarbeiroResponse execute(UUID id, AtualizarAvaliacaoBarbeiroRequest request) {
        // Buscar avaliação existente
        AvaliacaoBarbeiro avaliacao = avaliacaoBarbeiroService.findById(id)
            .orElseThrow(() -> new AvaliacaoBarbeiroNotFoundException(id));

        // Validar se pode ser atualizada
        validarPodeAtualizar(avaliacao);

        // Atualizar dados da entidade
        avaliacaoBarbeiroMapper.updateEntity(avaliacao, request);

        // Salvar usando o service existente
        AvaliacaoBarbeiro avaliacaoAtualizada = avaliacaoBarbeiroService.update(avaliacao);

        // Converter entidade para response
        return avaliacaoBarbeiroMapper.toResponse(avaliacaoAtualizada);
    }

    private void validarPodeAtualizar(AvaliacaoBarbeiro avaliacao) {
        // Verificar se não passou muito tempo desde a criação (ex: 24 horas)
        LocalDateTime limiteTempo = avaliacao.getDataCriacao().plusHours(24);
        
        if (LocalDateTime.now().isAfter(limiteTempo)) {
            throw new BusinessRuleException(
                "Não é possível atualizar avaliações após 24 horas da criação"
            );
        }

        // Verificar se o cliente ainda está ativo
        if (!avaliacao.getCliente().getAtivo()) {
            throw new BusinessRuleException("Cliente está inativo e não pode atualizar avaliações");
        }
    }
}