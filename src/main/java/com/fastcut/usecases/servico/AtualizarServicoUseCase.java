package com.fastcut.usecases.servico;

import com.fastcut.dtos.mappers.ServicoMapper;
import com.fastcut.dtos.requests.AtualizarServicoRequest;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Servico;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.exceptions.ServicoNotFoundException;

import com.fastcut.services.ServicoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class AtualizarServicoUseCase {

    private final ServicoService servicoService;
    private final ServicoMapper servicoMapper;

    public AtualizarServicoUseCase(ServicoService servicoService, ServicoMapper servicoMapper) {
        this.servicoService = servicoService;
        this.servicoMapper = servicoMapper;
    }

    @Transactional
    public ServicoResponse execute(UUID id, AtualizarServicoRequest request) {
        // Buscar serviço existente
        Servico servico = servicoService.findById(id)
            .orElseThrow(() -> new ServicoNotFoundException(id));

        // Validar se o nome não está sendo duplicado (se foi alterado)
        validarServicoDuplicado(id, request, servico);

        // Atualizar dados da entidade
        servicoMapper.updateEntity(servico, request);

        // Salvar usando o service existente
        Servico servicoAtualizado = servicoService.update(servico);

        // Converter entidade para response
        return servicoMapper.toResponse(servicoAtualizado);
    }

    private void validarServicoDuplicado(UUID id, AtualizarServicoRequest request, Servico servicoAtual) {
        // Só validar se o nome foi informado e é diferente do atual
        if (request.getNome() != null && !request.getNome().equals(servicoAtual.getNome())) {
            boolean exists = servicoService.existsByBarbeariaIdAndNomeAndIdNot(
                servicoAtual.getBarbearia().getId(),
                request.getNome(),
                id
            );

            if (exists) {
                throw new DuplicateResourceException(
                    String.format("Já existe um serviço com o nome '%s' nesta barbearia", 
                        request.getNome())
                );
            }
        }
    }
}