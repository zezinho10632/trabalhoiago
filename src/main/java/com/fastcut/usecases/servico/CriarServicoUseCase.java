package com.fastcut.usecases.servico;

import com.fastcut.dtos.mappers.ServicoMapper;
import com.fastcut.dtos.requests.CriarServicoRequest;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.Servico;
import com.fastcut.exceptions.BarbeariaInactiveException;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;

import com.fastcut.services.BarbeariaService;
import com.fastcut.services.ServicoService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class CriarServicoUseCase {

    private final ServicoService servicoService;
    private final BarbeariaService barbeariaService;
    private final ServicoMapper servicoMapper;

    public CriarServicoUseCase(ServicoService servicoService, BarbeariaService barbeariaService, ServicoMapper servicoMapper) {
        this.servicoService = servicoService;
        this.barbeariaService = barbeariaService;
        this.servicoMapper = servicoMapper;
    }

    @Transactional
    public ServicoResponse execute(UUID barbeariaId, CriarServicoRequest request) {
        // Validar se a barbearia existe e está ativa
        Barbearia barbearia = validarBarbearia(barbeariaId);

        // Validar se já existe um serviço com o mesmo nome na barbearia
        validarNomeUnico(request.getNome(), barbeariaId);

        // Converter request para entidade
        Servico servico = servicoMapper.toEntity(request);
        servico.setBarbearia(barbearia);

        // Salvar usando o service existente
        Servico servicoSalvo = servicoService.save(servico);

        // Converter entidade para response
        return servicoMapper.toResponse(servicoSalvo);
    }

    private Barbearia validarBarbearia(java.util.UUID barbeariaId) {
        Barbearia barbearia = barbeariaService.findById(barbeariaId)
            .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));

        if (!barbearia.getAtiva()) {
            throw new BarbeariaInactiveException(barbeariaId);
        }

        return barbearia;
    }

    private void validarNomeUnico(String nome, UUID barbeariaId) {
        boolean exists = servicoService.existsByBarbeariaIdAndNome(barbeariaId, nome);
        if (exists) {
            throw new BusinessRuleException(
                "Já existe um serviço com este nome nesta barbearia"
            );
        }
    }
}