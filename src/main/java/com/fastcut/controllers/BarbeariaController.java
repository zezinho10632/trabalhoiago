package com.fastcut.controllers;

import com.fastcut.dtos.mappers.AgendamentoMapper;
import com.fastcut.dtos.mappers.BarbeariaMapper;
import com.fastcut.dtos.mappers.BarbeiroBarbeariaMapper;
import com.fastcut.dtos.mappers.FotoBarbeariaMapper;
import com.fastcut.dtos.mappers.ServicoMapper;
import com.fastcut.dtos.requests.AtualizarBarbeariaRequest;
import com.fastcut.dtos.requests.CriarBarbeariaRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.dtos.responses.BarbeariaResponse;
import com.fastcut.dtos.responses.BarbeiroBarbeariaResponse;
import com.fastcut.dtos.responses.FotoBarbeariaResponse;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Barbearia;
import com.fastcut.entities.FotoBarbearia;
import com.fastcut.exceptions.BarbeariaNotFoundException;
import com.fastcut.exceptions.FotoBarbeariaNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.BarbeariaService;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.services.FotoBarbeariaService;
import com.fastcut.services.ServicoService;
import com.fastcut.usecases.barbearia.AtualizarBarbeariaUseCase;
import com.fastcut.usecases.barbearia.CriarBarbeariaUseCase;
import com.fastcut.usecases.barbearia.DeletarBarbeariaUseCase;
import com.fastcut.usecases.barbearia.DefinirFotoPrincipalBarbeariaUseCase;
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
@RequestMapping("/api/barbearias")
@Tag(name = "Barbearias", description = "Endpoints para gerenciamento de barbearias")
@SecurityRequirement(name = "Bearer Authentication")
public class BarbeariaController {

    private final CriarBarbeariaUseCase criarBarbeariaUseCase;
    private final AtualizarBarbeariaUseCase atualizarBarbeariaUseCase;
    private final DeletarBarbeariaUseCase deletarBarbeariaUseCase;
    private final BarbeariaService barbeariaService;
    private final BarbeariaMapper barbeariaMapper;
    private final FotoBarbeariaService fotoBarbeariaService;
    private final FotoBarbeariaMapper fotoBarbeariaMapper;
    private final ServicoService servicoService;
    private final ServicoMapper servicoMapper;
    private final AgendamentoService agendamentoService;
    private final AgendamentoMapper agendamentoMapper;
    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final BarbeiroBarbeariaMapper barbeiroBarbeariaMapper;
    private final com.fastcut.usecases.barbearia.UploadImagemBarbeariaUseCase uploadImagemBarbeariaUseCase;
    private final DefinirFotoPrincipalBarbeariaUseCase definirFotoPrincipalBarbeariaUseCase;

    public BarbeariaController(CriarBarbeariaUseCase criarBarbeariaUseCase,
                              AtualizarBarbeariaUseCase atualizarBarbeariaUseCase,
                              DeletarBarbeariaUseCase deletarBarbeariaUseCase,
                              BarbeariaService barbeariaService,
                              BarbeariaMapper barbeariaMapper,
                              FotoBarbeariaService fotoBarbeariaService,
                              FotoBarbeariaMapper fotoBarbeariaMapper,
                              ServicoService servicoService,
                              ServicoMapper servicoMapper,
                              AgendamentoService agendamentoService,
                              AgendamentoMapper agendamentoMapper,
                              BarbeiroBarbeariaService barbeiroBarbeariaService,
                              BarbeiroBarbeariaMapper barbeiroBarbeariaMapper,
                              com.fastcut.usecases.barbearia.UploadImagemBarbeariaUseCase uploadImagemBarbeariaUseCase,
                              DefinirFotoPrincipalBarbeariaUseCase definirFotoPrincipalBarbeariaUseCase) {
        this.criarBarbeariaUseCase = criarBarbeariaUseCase;
        this.atualizarBarbeariaUseCase = atualizarBarbeariaUseCase;
        this.deletarBarbeariaUseCase = deletarBarbeariaUseCase;
        this.barbeariaService = barbeariaService;
        this.barbeariaMapper = barbeariaMapper;
        this.fotoBarbeariaService = fotoBarbeariaService;
        this.fotoBarbeariaMapper = fotoBarbeariaMapper;
        this.servicoService = servicoService;
        this.servicoMapper = servicoMapper;
        this.agendamentoService = agendamentoService;
        this.agendamentoMapper = agendamentoMapper;
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.barbeiroBarbeariaMapper = barbeiroBarbeariaMapper;
        this.uploadImagemBarbeariaUseCase = uploadImagemBarbeariaUseCase;
        this.definirFotoPrincipalBarbeariaUseCase = definirFotoPrincipalBarbeariaUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar barbearia", description = "Cria uma nova barbearia")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Barbearia criada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BarbeariaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "409", description = "Barbearia já existe", content = @Content)
    })
    public BarbeariaResponse criarBarbearia(@Valid @RequestBody CriarBarbeariaRequest request) {
        return criarBarbeariaUseCase.execute(request);
    }

    @GetMapping
    @Operation(summary = "Listar barbearias", description = "Lista todas as barbearias")
    @ApiResponse(responseCode = "200", description = "Lista de barbearias retornada com sucesso")
    public List<BarbeariaResponse> listarBarbearias() {
        List<Barbearia> barbearias = barbeariaService.findAll();
        return barbearias.stream()
                .map(barbeariaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar barbearia por ID", description = "Busca uma barbearia específica pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Barbearia encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BarbeariaResponse.class))),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public BarbeariaResponse buscarBarbeariaPorId(@PathVariable UUID id) {
        Barbearia barbearia = barbeariaService.findById(id)
                .orElseThrow(() -> new BarbeariaNotFoundException(id));
        return barbeariaMapper.toResponse(barbearia);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar barbearia", description = "Atualiza os dados de uma barbearia")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Barbearia atualizada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = BarbeariaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public BarbeariaResponse atualizarBarbearia(@PathVariable UUID id, @Valid @RequestBody AtualizarBarbeariaRequest request) {
        return atualizarBarbeariaUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar barbearia", description = "Remove uma barbearia do sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Barbearia deletada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content),
            @ApiResponse(responseCode = "409", description = "Barbearia possui vínculos ativos", content = @Content)
    })
    public void deletarBarbearia(@PathVariable UUID id) {
        deletarBarbeariaUseCase.execute(id);
    }

    @GetMapping("/{id}/fotos")
    @Operation(summary = "Listar fotos da barbearia", description = "Lista todas as fotos de uma barbearia específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de fotos retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public List<FotoBarbeariaResponse> listarFotosBarbearia(@PathVariable UUID id) {
        // Verificar se a barbearia existe
        barbeariaService.findById(id)
                .orElseThrow(() -> new BarbeariaNotFoundException(id));
        
        // Buscar fotos da barbearia
        List<FotoBarbearia> fotos = fotoBarbeariaService.findByBarbeariaId(id);
        return fotos.stream()
                .map(fotoBarbeariaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}/servicos")
    @Operation(summary = "Listar serviços da barbearia", description = "Lista todos os serviços de uma barbearia específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de serviços retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public List<ServicoResponse> listarServicosBarbearia(@PathVariable UUID id) {
        // Verificar se a barbearia existe
        barbeariaService.findById(id)
                .orElseThrow(() -> new BarbeariaNotFoundException(id));
        
        // Buscar serviços da barbearia
        return servicoService.findByBarbeariaId(id).stream()
                .map(servicoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{barbeariaId}/fotos/{fotoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar foto da barbearia", description = "Remove uma foto específica da barbearia")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Foto deletada com sucesso", content = @Content),
            @ApiResponse(responseCode = "404", description = "Barbearia ou foto não encontrada", content = @Content)
    })
    public void deletarFotoBarbearia(
            @PathVariable UUID barbeariaId,
            @PathVariable UUID fotoId
    ) {
        // Verificar se a barbearia existe
        barbeariaService.findById(barbeariaId)
                .orElseThrow(() -> new BarbeariaNotFoundException(barbeariaId));

        // Verificar se a foto existe e pertence à barbearia
        FotoBarbearia foto = fotoBarbeariaService.findById(fotoId)
                .orElseThrow(() -> new FotoBarbeariaNotFoundException(fotoId));

        // Verificar se a foto pertence à barbearia especificada
        if (!foto.getBarbearia().getId().equals(barbeariaId)) {
            throw new FotoBarbeariaNotFoundException(fotoId);
        }

        // Deletar a foto
        fotoBarbeariaService.delete(fotoId);
    }

    @PostMapping(value = "/{id}/fotos", consumes = {"multipart/form-data"})
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Upload de foto da barbearia", description = "Envia e armazena localmente uma foto da barbearia. Opcionalmente pode definir a foto como principal.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Foto enviada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = FotoBarbeariaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Arquivo inválido", content = @Content),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public com.fastcut.dtos.responses.FotoBarbeariaResponse uploadFotoBarbearia(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "descricao", required = false) String descricao,
            @RequestParam(value = "fotoPrincipal", required = false, defaultValue = "false") Boolean fotoPrincipal
    ) {
        return uploadImagemBarbeariaUseCase.execute(id, file, descricao, fotoPrincipal);
    }

    @PutMapping("/{barbeariaId}/fotos/{fotoId}/principal")
    @Operation(summary = "Definir foto principal da barbearia", description = "Define uma foto específica como principal da barbearia")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Foto definida como principal com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = FotoBarbeariaResponse.class))),
            @ApiResponse(responseCode = "404", description = "Barbearia ou foto não encontrada", content = @Content),
            @ApiResponse(responseCode = "400", description = "Foto não pertence à barbearia especificada", content = @Content)
    })
    public FotoBarbeariaResponse definirFotoPrincipal(
            @PathVariable UUID barbeariaId,
            @PathVariable UUID fotoId
    ) {
        return definirFotoPrincipalBarbeariaUseCase.execute(barbeariaId, fotoId);
    }

    @GetMapping("/{id}/barbeiros")
    @Operation(summary = "Listar barbeiros da barbearia", description = "Lista todos os barbeiros vinculados a uma barbearia específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de barbeiros retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public List<BarbeiroBarbeariaResponse> listarBarbeirosBarbearia(@PathVariable UUID id) {
        // Verificar se a barbearia existe
        barbeariaService.findById(id)
                .orElseThrow(() -> new BarbeariaNotFoundException(id));
        
        // Buscar barbeiros da barbearia
        return barbeiroBarbeariaService.findByBarbeariaId(id).stream()
                .map(barbeiroBarbeariaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}/agendamentos")
    @Operation(summary = "Listar agendamentos da barbearia", description = "Lista todos os agendamentos de uma barbearia específica")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de agendamentos retornada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Barbearia não encontrada", content = @Content)
    })
    public List<AgendamentoResponse> listarAgendamentosBarbearia(@PathVariable UUID id) {
        // Verificar se a barbearia existe
        barbeariaService.findById(id)
                .orElseThrow(() -> new BarbeariaNotFoundException(id));
        
        // Buscar agendamentos da barbearia
        return agendamentoService.findByBarbeariaId(id)
                .stream()
                .map(agendamentoMapper::toResponse)
                .collect(Collectors.toList());
    }
}