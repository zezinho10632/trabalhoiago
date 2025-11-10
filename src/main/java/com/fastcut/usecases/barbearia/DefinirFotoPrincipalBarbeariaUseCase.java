package com.fastcut.usecases.barbearia;

import com.fastcut.dtos.mappers.FotoBarbeariaMapper;
import com.fastcut.dtos.responses.FotoBarbeariaResponse;
import com.fastcut.entities.FotoBarbearia;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.FotoBarbeariaNotFoundException;
import com.fastcut.services.BarbeariaService;
import com.fastcut.services.FotoBarbeariaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DefinirFotoPrincipalBarbeariaUseCase {

    private final BarbeariaService barbeariaService;
    private final FotoBarbeariaService fotoBarbeariaService;
    private final FotoBarbeariaMapper fotoBarbeariaMapper;

    @Transactional
    public FotoBarbeariaResponse execute(UUID barbeariaId, UUID fotoId) {
        // Verificar se a barbearia existe
        barbeariaService.findById(barbeariaId)
                .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));

        // Verificar se a foto existe
        FotoBarbearia foto = fotoBarbeariaService.findById(fotoId)
                .orElseThrow(() -> new FotoBarbeariaNotFoundException(fotoId));

        // Verificar se a foto pertence à barbearia especificada
        if (!foto.getBarbearia().getId().equals(barbeariaId)) {
            throw new FotoBarbeariaNotFoundException(fotoId);
        }

        // Remover foto principal atual (se existir)
        List<FotoBarbearia> fotosPrincipaisAtuais = fotoBarbeariaService.findAllFotosPrincipaisByBarbeariaId(barbeariaId);
        for (FotoBarbearia fotoPrincipalAtual : fotosPrincipaisAtuais) {
            fotoPrincipalAtual.removerComoPrincipal();
            fotoBarbeariaService.update(fotoPrincipalAtual);
        }

        // Definir a nova foto como principal
        foto.definirComoPrincipal();
        FotoBarbearia fotoAtualizada = fotoBarbeariaService.update(foto);

        return fotoBarbeariaMapper.toResponse(fotoAtualizada);
    }
}