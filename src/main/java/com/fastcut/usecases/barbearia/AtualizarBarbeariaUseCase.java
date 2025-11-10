package com.fastcut.usecases.barbearia;

import com.fastcut.dtos.mappers.BarbeariaMapper;
import com.fastcut.dtos.requests.AtualizarBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeariaResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.DuplicateResourceException;
import com.fastcut.services.BarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class AtualizarBarbeariaUseCase {

    private final BarbeariaService barbeariaService;
    private final BarbeariaMapper barbeariaMapper;

    public AtualizarBarbeariaUseCase(BarbeariaService barbeariaService, BarbeariaMapper barbeariaMapper) {
        this.barbeariaService = barbeariaService;
        this.barbeariaMapper = barbeariaMapper;
    }

    @Transactional
    public BarbeariaResponse execute(UUID id, AtualizarBarbeariaRequest request) {
        // Buscar barbearia existente
        Barbearia barbearia = barbeariaService.findById(id)
            .orElseThrow(() -> new BarbeariaNotFoundException(id));

        // Validar se a barbearia não está sendo duplicada (se nome, cidade ou estado mudaram)
        validarBarbeariaDuplicada(id, request);

        // Atualizar dados da entidade
        barbeariaMapper.updateEntity(barbearia, request);

        // Salvar usando o service existente
        Barbearia barbeariaAtualizada = barbeariaService.update(barbearia);

        // Converter entidade para response
        return barbeariaMapper.toResponse(barbeariaAtualizada);
    }

    private void validarBarbeariaDuplicada(UUID id, AtualizarBarbeariaRequest request) {
        // Só validar se nome, cidade ou estado foram informados
        if (request.getNome() != null || request.getCidade() != null || request.getEstado() != null) {
            // Buscar a barbearia atual para comparar
            Barbearia barbeariaAtual = barbeariaService.findById(id).orElse(null);
            if (barbeariaAtual == null) return;

            String nome = request.getNome() != null ? request.getNome() : barbeariaAtual.getNome();
            String cidade = request.getCidade() != null ? request.getCidade() : barbeariaAtual.getCidade();
            String estado = request.getEstado() != null ? request.getEstado() : barbeariaAtual.getEstado();

            // Verificar se existe outra barbearia com os mesmos dados (excluindo a atual)
            boolean exists = barbeariaService.existsByNomeAndCidadeAndEstadoAndIdNot(
                nome, cidade, estado, id
            );

            if (exists) {
                throw new DuplicateResourceException(
                    String.format("Já existe uma barbearia com o nome '%s' na cidade %s-%s", 
                        nome, cidade, estado)
                );
            }
        }
    }
}