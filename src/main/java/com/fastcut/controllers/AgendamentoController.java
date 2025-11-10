package com.fastcut.controllers;

import com.fastcut.dtos.mappers.AgendamentoMapper;
import com.fastcut.dtos.requests.AtualizarAgendamentoRequest;
import com.fastcut.dtos.requests.CriarAgendamentoRequest;
import com.fastcut.dtos.responses.AgendamentoResponse;
import com.fastcut.entities.Agendamento;
import com.fastcut.exceptions.AgendamentoNotFoundException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.usecases.agendamento.AtualizarAgendamentoUseCase;
import com.fastcut.usecases.agendamento.CriarAgendamentoUseCase;
import com.fastcut.usecases.agendamento.DeletarAgendamentoUseCase;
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

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/agendamentos")
@Tag(name = "Agendamentos", description = "Endpoints para gerenciamento de agendamentos")
@SecurityRequirement(name = "Bearer Authentication")
public class AgendamentoController {

    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final AtualizarAgendamentoUseCase atualizarAgendamentoUseCase;
    private final DeletarAgendamentoUseCase deletarAgendamentoUseCase;
    private final AgendamentoService agendamentoService;
    private final AgendamentoMapper agendamentoMapper;

    public AgendamentoController(CriarAgendamentoUseCase criarAgendamentoUseCase,
                                AtualizarAgendamentoUseCase atualizarAgendamentoUseCase,
                                DeletarAgendamentoUseCase deletarAgendamentoUseCase,
                                AgendamentoService agendamentoService,
                                AgendamentoMapper agendamentoMapper) {
        this.criarAgendamentoUseCase = criarAgendamentoUseCase;
        this.atualizarAgendamentoUseCase = atualizarAgendamentoUseCase;
        this.deletarAgendamentoUseCase = deletarAgendamentoUseCase;
        this.agendamentoService = agendamentoService;
        this.agendamentoMapper = agendamentoMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgendamentoResponse criarAgendamento(@Valid @RequestBody CriarAgendamentoRequest request) {
        return criarAgendamentoUseCase.execute(request);
    }

    @GetMapping
    public List<AgendamentoResponse> listarAgendamentos() {
        List<Agendamento> agendamentos = agendamentoService.findAll();
        return agendamentos.stream()
                .map(agendamentoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public AgendamentoResponse buscarAgendamentoPorId(@PathVariable UUID id) {
        Agendamento agendamento = agendamentoService.findById(id)
                .orElseThrow(() -> new AgendamentoNotFoundException(id));
        return agendamentoMapper.toResponse(agendamento);
    }

    @PutMapping("/{id}")
    public AgendamentoResponse atualizarAgendamento(@PathVariable UUID id, @Valid @RequestBody AtualizarAgendamentoRequest request) {
        return atualizarAgendamentoUseCase.execute(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletarAgendamento(@PathVariable UUID id) {
        deletarAgendamentoUseCase.execute(id);
    }
}