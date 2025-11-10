package com.fastcut.usecases.avaliacao;

import com.fastcut.dtos.mappers.AvaliacaoBarbeariaMapper;
import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeariaResponse;
import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.exceptions.AvaliacaoBarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AvaliacaoBarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class AtualizarAvaliacaoBarbeariaUseCase {

    private final AvaliacaoBarbeariaService avaliacaoBarbeariaService;
    private final AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper;

    public AtualizarAvaliacaoBarbeariaUseCase(AvaliacaoBarbeariaService avaliacaoBarbeariaService, AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper) {
        this.avaliacaoBarbeariaService = avaliacaoBarbeariaService;
        this.avaliacaoBarbeariaMapper = avaliacaoBarbeariaMapper;
    }

    @Transactional
    public AvaliacaoBarbeariaResponse execute(UUID id, AtualizarAvaliacaoBarbeariaRequest request) {
        // Buscar avaliação existente
        AvaliacaoBarbearia avaliacao = avaliacaoBarbeariaService.findById(id)
            .orElseThrow(() -> new AvaliacaoBarbeariaNotFoundException(id));

        // Validar se pode ser atualizada
        validarPodeAtualizar(avaliacao);

        // Atualizar dados da entidade
        avaliacaoBarbeariaMapper.updateEntity(avaliacao, request);

        // Salvar usando o service existente
        AvaliacaoBarbearia avaliacaoAtualizada = avaliacaoBarbeariaService.update(avaliacao);

        // Converter entidade para response
        return avaliacaoBarbeariaMapper.toResponse(avaliacaoAtualizada);
    }

    private void validarPodeAtualizar(AvaliacaoBarbearia avaliacao) {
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