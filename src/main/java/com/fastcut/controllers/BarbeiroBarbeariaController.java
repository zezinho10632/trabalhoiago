package com.fastcut.controllers;

import com.fastcut.dtos.mappers.BarbeiroBarbeariaMapper;
import com.fastcut.dtos.requests.AtualizarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.requests.CriarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeiroBarbeariaResponse;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.exceptions.BarbeiroBarbeariaNotFoundException;
import com.fastcut.services.BarbeiroBarbeariaService;
import com.fastcut.usecases.barbeirobarbearia.AtualizarBarbeiroBarbeariaUseCase;
import com.fastcut.usecases.barbeirobarbearia.CriarBarbeiroBarbeariaUseCase;
import com.fastcut.usecases.barbeirobarbearia.DeletarBarbeiroBarbeariaUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/barbeiro-barbearia")
public class BarbeiroBarbeariaController {

    private final CriarBarbeiroBarbeariaUseCase criarBarbeiroBarbeariaUseCase;
    private final AtualizarBarbeiroBarbeariaUseCase atualizarBarbeiroBarbeariaUseCase;
    private final DeletarBarbeiroBarbeariaUseCase deletarBarbeiroBarbeariaUseCase;
    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final BarbeiroBarbeariaMapper barbeiroBarbeariaMapper;

    public BarbeiroBarbeariaController(CriarBarbeiroBarbeariaUseCase criarBarbeiroBarbeariaUseCase,
                                      AtualizarBarbeiroBarbeariaUseCase atualizarBarbeiroBarbeariaUseCase,
                                      DeletarBarbeiroBarbeariaUseCase deletarBarbeiroBarbeariaUseCase,
                                      BarbeiroBarbeariaService barbeiroBarbeariaService,
                                      BarbeiroBarbeariaMapper barbeiroBarbeariaMapper) {
        this.criarBarbeiroBarbeariaUseCase = criarBarbeiroBarbeariaUseCase;
        this.atualizarBarbeiroBarbeariaUseCase = atualizarBarbeiroBarbeariaUseCase;
        this.deletarBarbeiroBarbeariaUseCase = deletarBarbeiroBarbeariaUseCase;
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.barbeiroBarbeariaMapper = barbeiroBarbeariaMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BarbeiroBarbeariaResponse criarBarbeiroBarbearia(@Valid @RequestBody CriarBarbeiroBarbeariaRequest request) {
        return criarBarbeiroBarbeariaUseCase.execute(request);
    }

    @GetMapping
    public List<BarbeiroBarbeariaResponse> listarBarbeiroBarbearias() {
        List<BarbeiroBarbearia> barbeiroBarbearias = barbeiroBarbeariaService.findAll();
        return barbeiroBarbearias.stream()
                .map(barbeiroBarbeariaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public BarbeiroBarbeariaResponse buscarBarbeiroBarbeariaPorId(@PathVariable UUID id) {
        BarbeiroBarbearia barbeiroBarbearia = barbeiroBarbeariaService.findById(id)
                .orElseThrow(() -> new BarbeiroBarbeariaNotFoundException(id));
        return barbeiroBarbeariaMapper.toResponse(barbeiroBarbearia);
    }

    @PutMapping("/{id}")
    public BarbeiroBarbeariaResponse atualizarBarbeiroBarbearia(@PathVariable UUID id, @Valid @RequestBody AtualizarBarbeiroBarbeariaRequest request) {
        return atualizarBarbeiroBarbeariaUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarBarbeiroBarbearia(@PathVariable UUID id) {
        deletarBarbeiroBarbeariaUseCase.execute(id);
    }
}