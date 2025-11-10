package com.fastcut.usecases.servico;

import com.fastcut.dtos.mappers.ServicoMapper;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Servico;
import com.fastcut.exceptions.ServicoNotFoundException;
import com.fastcut.services.FileStorageService;
import com.fastcut.services.ServicoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadImagemServicoUseCase {

    private final ServicoService servicoService;
    private final FileStorageService fileStorageService;
    private final ServicoMapper servicoMapper;

    public ServicoResponse execute(UUID servicoId, MultipartFile file) {
        Servico servico = servicoService.findById(servicoId)
                .orElseThrow(() -> new ServicoNotFoundException(servicoId));

        String url = fileStorageService.saveServicoImage(servicoId, file);
        servico.setImagemUrl(url);
        Servico atualizado = servicoService.update(servico);

        return servicoMapper.toResponse(atualizado);
    }
}