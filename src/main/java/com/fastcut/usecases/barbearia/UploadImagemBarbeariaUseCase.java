package com.fastcut.usecases.barbearia;

import com.fastcut.dtos.mappers.FotoBarbeariaMapper;
import com.fastcut.dtos.responses.FotoBarbeariaResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.FotoBarbearia;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.services.FileStorageService;
import com.fastcut.services.FotoBarbeariaService;
import com.fastcut.services.BarbeariaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadImagemBarbeariaUseCase {

    private final BarbeariaService barbeariaService;
    private final FileStorageService fileStorageService;
    private final FotoBarbeariaService fotoBarbeariaService;
    private final FotoBarbeariaMapper fotoBarbeariaMapper;

    public FotoBarbeariaResponse execute(UUID barbeariaId, MultipartFile file, String descricao, Boolean fotoPrincipal) {
        Barbearia barbearia = barbeariaService.findById(barbeariaId)
                .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));

        // Se esta foto será principal, remover a principal atual
        if (fotoPrincipal != null && fotoPrincipal) {
            fotoBarbeariaService.findFotoPrincipalByBarbeariaId(barbeariaId)
                    .ifPresent(fotoAtual -> {
                        fotoAtual.removerComoPrincipal();
                        fotoBarbeariaService.save(fotoAtual);
                    });
        }

        String url = fileStorageService.saveBarbeariaImage(barbeariaId, file);

        FotoBarbearia foto = FotoBarbearia.builder()
                .barbearia(barbearia)
                .urlFoto(url)
                .descricao(descricao)
                .fotoPrincipal(fotoPrincipal != null ? fotoPrincipal : false)
                .build();

        FotoBarbearia salva = fotoBarbeariaService.save(foto);
        return fotoBarbeariaMapper.toResponse(salva);
    }

    // Método de compatibilidade para não quebrar código existente
    public FotoBarbeariaResponse execute(UUID barbeariaId, MultipartFile file, String descricao) {
        return execute(barbeariaId, file, descricao, false);
    }
}