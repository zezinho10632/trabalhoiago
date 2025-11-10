package com.fastcut.controllers;

import com.fastcut.dtos.mappers.UsuarioMapper;
import com.fastcut.dtos.requests.AtualizarUsuarioRequest;
import com.fastcut.dtos.requests.CriarUsuarioRequest;
import com.fastcut.dtos.responses.UsuarioResponse;
import com.fastcut.entities.Usuario;
import com.fastcut.exceptions.UsuarioNotFoundException;
import com.fastcut.services.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuários", description = "Endpoints para gerenciamento de usuários")
@SecurityRequirement(name = "Bearer Authentication")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final UsuarioMapper usuarioMapper;
    private final com.fastcut.usecases.usuario.UploadFotoPerfilUsuarioUseCase uploadFotoPerfilUsuarioUseCase;

    public UsuarioController(UsuarioService usuarioService, UsuarioMapper usuarioMapper,
                             com.fastcut.usecases.usuario.UploadFotoPerfilUsuarioUseCase uploadFotoPerfilUsuarioUseCase) {
        this.usuarioService = usuarioService;
        this.usuarioMapper = usuarioMapper;
        this.uploadFotoPerfilUsuarioUseCase = uploadFotoPerfilUsuarioUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse criarUsuario(@Valid @RequestBody CriarUsuarioRequest request) {
        Usuario usuario = usuarioMapper.toEntity(request);
        Usuario usuarioSalvo = usuarioService.save(usuario);
        return usuarioMapper.toResponse(usuarioSalvo);
    }

    @GetMapping
    public List<UsuarioResponse> listarUsuarios() {
        List<Usuario> usuarios = usuarioService.findAll();
        return usuarios.stream()
                .map(usuarioMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UsuarioResponse buscarUsuarioPorId(@PathVariable UUID id) {
        Usuario usuario = usuarioService.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        return usuarioMapper.toResponse(usuario);
    }

    @PutMapping("/{id}")
    public UsuarioResponse atualizarUsuario(@PathVariable UUID id, @Valid @RequestBody AtualizarUsuarioRequest request) {
        Usuario usuario = usuarioService.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException(id));
        
        usuarioMapper.updateEntity(usuario, request);
        Usuario usuarioAtualizado = usuarioService.update(usuario);
        return usuarioMapper.toResponse(usuarioAtualizado);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarUsuario(@PathVariable UUID id) {
        if (!usuarioService.findById(id).isPresent()) {
            throw new UsuarioNotFoundException(id);
        }
        usuarioService.delete(id);
    }

    @PostMapping(value = "/{id}/foto", consumes = {"multipart/form-data"})
    public UsuarioResponse uploadFotoPerfil(@PathVariable UUID id, @RequestParam("file") MultipartFile file) {
        return uploadFotoPerfilUsuarioUseCase.execute(id, file);
    }
}