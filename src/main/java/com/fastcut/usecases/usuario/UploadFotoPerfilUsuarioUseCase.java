package com.fastcut.usecases.usuario;

import com.fastcut.dtos.mappers.UsuarioMapper;
import com.fastcut.dtos.responses.UsuarioResponse;
import com.fastcut.entities.Usuario;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.FileStorageService;
import com.fastcut.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadFotoPerfilUsuarioUseCase {

    private final UsuarioService usuarioService;
    private final FileStorageService fileStorageService;
    private final UsuarioMapper usuarioMapper;

    public UsuarioResponse execute(UUID usuarioId, MultipartFile file) {
        Usuario usuario = usuarioService.findById(usuarioId)
                .orElseThrow(() -> new UsuarioNotFoundException(usuarioId));

        String url = fileStorageService.saveUsuarioProfileImage(usuarioId, file);
        usuario.setFotoPerfil(url);
        Usuario atualizado = usuarioService.update(usuario);

        return usuarioMapper.toResponse(atualizado);
    }
}