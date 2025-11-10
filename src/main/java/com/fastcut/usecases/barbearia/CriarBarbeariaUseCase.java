package com.fastcut.usecases.barbearia;

import com.fastcut.dtos.mappers.BarbeariaMapper;
import com.fastcut.dtos.requests.CriarBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeariaResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.services.BarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CriarBarbeariaUseCase {

    private final BarbeariaService barbeariaService;
    private final BarbeariaMapper barbeariaMapper;

    public CriarBarbeariaUseCase(BarbeariaService barbeariaService, BarbeariaMapper barbeariaMapper) {
        this.barbeariaService = barbeariaService;
        this.barbeariaMapper = barbeariaMapper;
    }

    @Transactional
    public BarbeariaResponse execute(CriarBarbeariaRequest request) {
        // Validação: verificar se já existe uma barbearia com o mesmo nome na mesma cidade
        validarBarbeariaDuplicada(request);

        // Converter DTO para entidade
        Barbearia barbearia = barbeariaMapper.toEntity(request);

        // Salvar usando o service existente
        Barbearia barbeariaSalva = barbeariaService.save(barbearia);

        // Converter entidade para response
        return barbeariaMapper.toResponse(barbeariaSalva);
    }

    private void validarBarbeariaDuplicada(CriarBarbeariaRequest request) {
        boolean exists = barbeariaService.existsByNomeAndCidadeAndEstado(
            request.getNome(), 
            request.getCidade(), 
            request.getEstado()
        );
        
        if (exists) {
            throw new DuplicateResourceException(
                String.format("Já existe uma barbearia com o nome '%s' na cidade %s-%s", 
                    request.getNome(), request.getCidade(), request.getEstado())
            );
        }
    }
}