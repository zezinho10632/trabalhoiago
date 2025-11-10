package com.fastcut.controllers;

import com.fastcut.dtos.mappers.AvaliacaoBarbeariaMapper;
import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeariaRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeariaResponse;
import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.exceptions.AvaliacaoBarbeariaNotFoundException;
import com.fastcut.services.AvaliacaoBarbeariaService;
import com.fastcut.usecases.avaliacao.AtualizarAvaliacaoBarbeariaUseCase;
import com.fastcut.usecases.avaliacao.CriarAvaliacaoBarbeariaUseCase;
import com.fastcut.usecases.avaliacao.DeletarAvaliacaoBarbeariaUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/avaliacoes-barbearia")
public class AvaliacaoBarbeariaController {

    private final CriarAvaliacaoBarbeariaUseCase criarAvaliacaoBarbeariaUseCase;
    private final AtualizarAvaliacaoBarbeariaUseCase atualizarAvaliacaoBarbeariaUseCase;
    private final DeletarAvaliacaoBarbeariaUseCase deletarAvaliacaoBarbeariaUseCase;
    private final AvaliacaoBarbeariaService avaliacaoBarbeariaService;
    private final AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper;

    public AvaliacaoBarbeariaController(CriarAvaliacaoBarbeariaUseCase criarAvaliacaoBarbeariaUseCase,
                                       AtualizarAvaliacaoBarbeariaUseCase atualizarAvaliacaoBarbeariaUseCase,
                                       DeletarAvaliacaoBarbeariaUseCase deletarAvaliacaoBarbeariaUseCase,
                                       AvaliacaoBarbeariaService avaliacaoBarbeariaService,
                                       AvaliacaoBarbeariaMapper avaliacaoBarbeariaMapper) {
        this.criarAvaliacaoBarbeariaUseCase = criarAvaliacaoBarbeariaUseCase;
        this.atualizarAvaliacaoBarbeariaUseCase = atualizarAvaliacaoBarbeariaUseCase;
        this.deletarAvaliacaoBarbeariaUseCase = deletarAvaliacaoBarbeariaUseCase;
        this.avaliacaoBarbeariaService = avaliacaoBarbeariaService;
        this.avaliacaoBarbeariaMapper = avaliacaoBarbeariaMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AvaliacaoBarbeariaResponse criarAvaliacaoBarbearia(@Valid @RequestBody CriarAvaliacaoBarbeariaRequest request) {
        return criarAvaliacaoBarbeariaUseCase.execute(request);
    }

    @GetMapping
    public List<AvaliacaoBarbeariaResponse> listarAvaliacoesBarbearia() {
        List<AvaliacaoBarbearia> avaliacoes = avaliacaoBarbeariaService.findAll();
        return avaliacoes.stream()
                .map(avaliacaoBarbeariaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AvaliacaoBarbeariaResponse buscarAvaliacaoBarbeariaPorId(@PathVariable UUID id) {
        AvaliacaoBarbearia avaliacao = avaliacaoBarbeariaService.findById(id)
                .orElseThrow(() -> new AvaliacaoBarbeariaNotFoundException(id));
        return avaliacaoBarbeariaMapper.toResponse(avaliacao);
    }

    @PutMapping("/{id}")
    public AvaliacaoBarbeariaResponse atualizarAvaliacaoBarbearia(@PathVariable UUID id, @Valid @RequestBody AtualizarAvaliacaoBarbeariaRequest request) {
        return atualizarAvaliacaoBarbeariaUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAvaliacaoBarbearia(@PathVariable UUID id) {
        deletarAvaliacaoBarbeariaUseCase.execute(id);
    }
}