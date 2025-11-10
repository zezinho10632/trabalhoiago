package com.fastcut.usecases.barbeirobarbearia;

import com.fastcut.dtos.mappers.BarbeiroBarbeariaMapper;
import com.fastcut.dtos.requests.AtualizarBarbeiroBarbeariaRequest;
import com.fastcut.dtos.responses.BarbeiroBarbeariaResponse;
import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.enums.StatusAgendamento;
import com.fastcut.exceptions.BarbeiroBarbeariaNotFoundException;
import com.fastcut.exceptions.BusinessRuleException;
import com.fastcut.services.AgendamentoService;
import com.fastcut.services.BarbeiroBarbeariaService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.UUID;

@Component
public class AtualizarBarbeiroBarbeariaUseCase {

    private final BarbeiroBarbeariaService barbeiroBarbeariaService;
    private final AgendamentoService agendamentoService;
    private final BarbeiroBarbeariaMapper barbeiroBarbeariaMapper;

    public AtualizarBarbeiroBarbeariaUseCase(BarbeiroBarbeariaService barbeiroBarbeariaService, AgendamentoService agendamentoService, 
                                            BarbeiroBarbeariaMapper barbeiroBarbeariaMapper) {
        this.barbeiroBarbeariaService = barbeiroBarbeariaService;
        this.agendamentoService = agendamentoService;
        this.barbeiroBarbeariaMapper = barbeiroBarbeariaMapper;
    }

    @Transactional
    public BarbeiroBarbeariaResponse execute(UUID id, AtualizarBarbeiroBarbeariaRequest request) {
        // Buscar vinculação existente
        BarbeiroBarbearia barbeiroBarbearia = barbeiroBarbeariaService.findById(id)
            .orElseThrow(() -> new BarbeiroBarbeariaNotFoundException(id));

        // Validar se pode ser atualizada
        validarPodeAtualizar(barbeiroBarbearia, request);

        // Atualizar dados da entidade
        barbeiroBarbeariaMapper.updateEntity(barbeiroBarbearia, request);

        // Salvar usando o service existente
        BarbeiroBarbearia vinculacaoAtualizada = barbeiroBarbeariaService.update(barbeiroBarbearia);

        // Converter entidade para response
        return barbeiroBarbeariaMapper.toResponse(vinculacaoAtualizada);
    }

    private void validarPodeAtualizar(BarbeiroBarbearia barbeiroBarbearia, AtualizarBarbeiroBarbeariaRequest request) {
        // Se está tentando desativar a vinculação, verificar se não há agendamentos ativos
        if (request.getAtivo() != null && !request.getAtivo() && barbeiroBarbearia.getAtivo()) {
            boolean temAgendamentosAtivos = agendamentoService.existsByBarbeiroIdAndStatusIn(
                barbeiroBarbearia.getBarbeiro().getId(),
                Arrays.asList(StatusAgendamento.AGENDADO, StatusAgendamento.CONFIRMADO, StatusAgendamento.EM_ANDAMENTO)
            );

            if (temAgendamentosAtivos) {
                throw new BusinessRuleException(
                    "Não é possível desativar a vinculação pois o barbeiro possui agendamentos ativos. " +
                    "Cancele ou conclua todos os agendamentos antes de desativar"
                );
            }
        }
    }
}