package com.fastcut.controllers;

import com.fastcut.dtos.mappers.AvaliacaoBarbeiroMapper;
import com.fastcut.dtos.requests.AtualizarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.requests.CriarAvaliacaoBarbeiroRequest;
import com.fastcut.dtos.responses.AvaliacaoBarbeiroResponse;
import com.fastcut.entities.AvaliacaoBarbeiro;
import com.fastcut.exceptions.AvaliacaoBarbeiroNotFoundException;
import com.fastcut.services.AvaliacaoBarbeiroService;
import com.fastcut.usecases.avaliacao.AtualizarAvaliacaoBarbeiroUseCase;
import com.fastcut.usecases.avaliacao.CriarAvaliacaoBarbeiroUseCase;
import com.fastcut.usecases.avaliacao.DeletarAvaliacaoBarbeiroUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/avaliacoes-barbeiro")
public class AvaliacaoBarbeiroController {

    private final CriarAvaliacaoBarbeiroUseCase criarAvaliacaoBarbeiroUseCase;
    private final AtualizarAvaliacaoBarbeiroUseCase atualizarAvaliacaoBarbeiroUseCase;
    private final DeletarAvaliacaoBarbeiroUseCase deletarAvaliacaoBarbeiroUseCase;
    private final AvaliacaoBarbeiroService avaliacaoBarbeiroService;
    private final AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper;

    public AvaliacaoBarbeiroController(CriarAvaliacaoBarbeiroUseCase criarAvaliacaoBarbeiroUseCase,
                                      AtualizarAvaliacaoBarbeiroUseCase atualizarAvaliacaoBarbeiroUseCase,
                                      DeletarAvaliacaoBarbeiroUseCase deletarAvaliacaoBarbeiroUseCase,
                                      AvaliacaoBarbeiroService avaliacaoBarbeiroService,
                                      AvaliacaoBarbeiroMapper avaliacaoBarbeiroMapper) {
        this.criarAvaliacaoBarbeiroUseCase = criarAvaliacaoBarbeiroUseCase;
        this.atualizarAvaliacaoBarbeiroUseCase = atualizarAvaliacaoBarbeiroUseCase;
        this.deletarAvaliacaoBarbeiroUseCase = deletarAvaliacaoBarbeiroUseCase;
        this.avaliacaoBarbeiroService = avaliacaoBarbeiroService;
        this.avaliacaoBarbeiroMapper = avaliacaoBarbeiroMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AvaliacaoBarbeiroResponse criarAvaliacaoBarbeiro(@Valid @RequestBody CriarAvaliacaoBarbeiroRequest request) {
        return criarAvaliacaoBarbeiroUseCase.execute(request);
    }

    @GetMapping
    public List<AvaliacaoBarbeiroResponse> listarAvaliacoesBarbeiro() {
        List<AvaliacaoBarbeiro> avaliacoes = avaliacaoBarbeiroService.findAll();
        return avaliacoes.stream()
                .map(avaliacaoBarbeiroMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AvaliacaoBarbeiroResponse buscarAvaliacaoBarbeiroPorId(@PathVariable UUID id) {
        AvaliacaoBarbeiro avaliacao = avaliacaoBarbeiroService.findById(id)
                .orElseThrow(() -> new AvaliacaoBarbeiroNotFoundException(id));
        return avaliacaoBarbeiroMapper.toResponse(avaliacao);
    }

    @PutMapping("/{id}")
    public AvaliacaoBarbeiroResponse atualizarAvaliacaoBarbeiro(@PathVariable UUID id, @Valid @RequestBody AtualizarAvaliacaoBarbeiroRequest request) {
        return atualizarAvaliacaoBarbeiroUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAvaliacaoBarbeiro(@PathVariable UUID id) {
        deletarAvaliacaoBarbeiroUseCase.execute(id);
    }
}