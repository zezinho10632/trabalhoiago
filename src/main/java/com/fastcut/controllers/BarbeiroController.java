package com.fastcut.controllers;

import com.fastcut.dtos.responses.FotoBarbeiroResponse;
import com.fastcut.usecases.barbeiro.UploadImagemBarbeiroUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.UUID;

@RestController
@RequestMapping("/api/barbeiros")
@Tag(name = "Barbeiros", description = "Endpoints para gerenciamento de barbeiros")
@SecurityRequirement(name = "Bearer Authentication")
public class BarbeiroController {

    private final UploadImagemBarbeiroUseCase uploadImagemBarbeiroUseCase;

    public BarbeiroController(UploadImagemBarbeiroUseCase uploadImagemBarbeiroUseCase) {
        this.uploadImagemBarbeiroUseCase = uploadImagemBarbeiroUseCase;
    }

    @PostMapping(value = "/{id}/fotos", consumes = {"multipart/form-data"})
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Upload de foto do barbeiro", description = "Envia e armazena localmente uma foto do barbeiro")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Foto enviada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = FotoBarbeiroResponse.class)))
    })
    public FotoBarbeiroResponse uploadFotoBarbeiro(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "descricao", required = false) String descricao
    ) {
        return uploadImagemBarbeiroUseCase.execute(id, file, descricao);
    }
}