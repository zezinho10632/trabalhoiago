package com.fastcut.usecases.barbeiro;

import com.fastcut.dtos.mappers.FotoBarbeiroMapper;
import com.fastcut.dtos.responses.FotoBarbeiroResponse;
import com.fastcut.entities.FotoBarbeiro;
import com.fastcut.entities.Usuario;
import com.fastcut.enums.TipoUsuario;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.FileStorageService;
import com.fastcut.services.FotoBarbeiroService;
import com.fastcut.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UploadImagemBarbeiroUseCase {

    private final UsuarioService usuarioService;
    private final FileStorageService fileStorageService;
    private final FotoBarbeiroService fotoBarbeiroService;
    private final FotoBarbeiroMapper fotoBarbeiroMapper;

    public FotoBarbeiroResponse execute(UUID barbeiroId, MultipartFile file, String descricao) {
        Usuario barbeiro = usuarioService.findById(barbeiroId)
                .orElseThrow(() -> new UsuarioNotFoundException(barbeiroId));

        if (!Boolean.TRUE.equals(barbeiro.getAtivo())) {
            throw new IllegalStateException("Barbeiro inativo não pode enviar fotos");
        }
        if (!TipoUsuario.BARBEIRO.equals(barbeiro.getTipoUsuario())) {
            throw new IllegalStateException("Usuário informado não é um barbeiro");
        }

        String url = fileStorageService.saveBarbeiroImage(barbeiroId, file);

        FotoBarbeiro foto = FotoBarbeiro.builder()
                .barbeiro(barbeiro)
                .urlFoto(url)
                .descricao(descricao)
                .fotoPrincipal(false)
                .build();

        FotoBarbeiro salva = fotoBarbeiroService.save(foto);
        return fotoBarbeiroMapper.toResponse(salva);
    }
}