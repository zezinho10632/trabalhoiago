package com.fastcut.controllers;

import com.fastcut.dtos.mappers.AgendamentoMapper;
import com.fastcut.dtos.mappers.ServicoMapper;
import com.fastcut.dtos.requests.AtualizarServicoRequest;
import com.fastcut.dtos.requests.CriarServicoRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.dtos.responses.ServicoResponse;
import com.fastcut.entities.Servico;
import com.fastcut.exceptions.ServicoNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.ServicoService;
import com.fastcut.usecases.servico.AtualizarServicoUseCase;
import com.fastcut.usecases.servico.CriarServicoUseCase;
import com.fastcut.usecases.servico.DeletarServicoUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/servicos")
public class ServicoController {

    private final CriarServicoUseCase criarServicoUseCase;
    private final AtualizarServicoUseCase atualizarServicoUseCase;
    private final DeletarServicoUseCase deletarServicoUseCase;
    private final com.fastcut.usecases.servico.UploadImagemServicoUseCase uploadImagemServicoUseCase;
    private final ServicoService servicoService;
    private final ServicoMapper servicoMapper;
    private final AgendamentoService agendamentoService;
    private final AgendamentoMapper agendamentoMapper;

    public ServicoController(CriarServicoUseCase criarServicoUseCase,
                            AtualizarServicoUseCase atualizarServicoUseCase,
                            DeletarServicoUseCase deletarServicoUseCase,
                            ServicoService servicoService,
                            ServicoMapper servicoMapper,
                            AgendamentoService agendamentoService,
                            AgendamentoMapper agendamentoMapper,
                            com.fastcut.usecases.servico.UploadImagemServicoUseCase uploadImagemServicoUseCase) {
        this.criarServicoUseCase = criarServicoUseCase;
        this.atualizarServicoUseCase = atualizarServicoUseCase;
        this.deletarServicoUseCase = deletarServicoUseCase;
        this.servicoService = servicoService;
        this.servicoMapper = servicoMapper;
        this.agendamentoService = agendamentoService;
        this.agendamentoMapper = agendamentoMapper;
        this.uploadImagemServicoUseCase = uploadImagemServicoUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ServicoResponse criarServico(@RequestParam UUID barbeariaId, @Valid @RequestBody CriarServicoRequest request) {
        return criarServicoUseCase.execute(barbeariaId, request);
    }

    @GetMapping
    public List<ServicoResponse> listarServicos() {
        List<Servico> servicos = servicoService.findAll();
        return servicos.stream()
                .map(servicoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ServicoResponse buscarServicoPorId(@PathVariable UUID id) {
        Servico servico = servicoService.findById(id)
                .orElseThrow(() -> new ServicoNotFoundException(id));
        return servicoMapper.toResponse(servico);
    }

    @PutMapping("/{id}")
    public ServicoResponse atualizarServico(@PathVariable UUID id, @Valid @RequestBody AtualizarServicoRequest request) {
        return atualizarServicoUseCase.execute(id, request);
    }

    @PostMapping(value = "/{id}/imagem", consumes = {"multipart/form-data"})
    public ServicoResponse uploadImagem(@PathVariable UUID id, @RequestParam("file") MultipartFile file) {
        return uploadImagemServicoUseCase.execute(id, file);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarServico(@PathVariable UUID id) {
        deletarServicoUseCase.execute(id);
    }

    @GetMapping("/{id}/agendamentos")
    public List<AgendamentoResponse> listarAgendamentosPorServico(@PathVariable UUID id) {
        // Verifica se o serviço existe
        servicoService.findById(id)
                .orElseThrow(() -> new ServicoNotFoundException("Serviço não encontrado com ID: " + id));
        
        return agendamentoService.findByServicoId(id)
                .stream()
                .map(agendamentoMapper::toResponse)
                .collect(Collectors.toList());
    }
}