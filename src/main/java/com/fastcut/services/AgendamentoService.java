package com.fastcut.services;

import com.fastcut.entities.Agendamento;
import com.fastcut.enums.StatusAgendamento;
import com.fastcut.repositories.AgendamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    public Optional<Agendamento> findById(UUID id) {
        return agendamentoRepository.findById(id);
    }

    public List<Agendamento> findAll() {
        return agendamentoRepository.findAll();
    }

    public Agendamento save(Agendamento agendamento) {
        return agendamentoRepository.save(agendamento);
    }

    public Agendamento update(Agendamento agendamento) {
        return agendamentoRepository.save(agendamento);
    }

    public void delete(UUID id) {
        agendamentoRepository.deleteById(id);
    }

    public boolean existsByBarbeiroIdAndDataHoraAgendamentoAndStatusInAndIdNot(
            UUID barbeiroId, 
            LocalDateTime dataHoraAgendamento, 
            List<StatusAgendamento> status, 
            UUID id) {
        return agendamentoRepository.existsByBarbeiroIdAndDataHoraAgendamentoAndStatusInAndIdNot(
                barbeiroId, dataHoraAgendamento, status, id);
    }

    public boolean existsByServicoIdAndStatusIn(UUID servicoId, List<StatusAgendamento> status) {
        return agendamentoRepository.existsByServicoIdAndStatusIn(servicoId, status);
    }

    public boolean existsByBarbeiroId(UUID barbeiroId) {
        return agendamentoRepository.existsByBarbeiroId(barbeiroId);
    }

    public boolean existsByBarbeiroIdAndStatusIn(UUID barbeiroId, List<StatusAgendamento> status) {
        return agendamentoRepository.existsByBarbeiroIdAndStatusIn(barbeiroId, status);
    }

    public boolean existsByBarbeariaIdAndStatusIn(UUID barbeariaId, List<StatusAgendamento> status) {
        return agendamentoRepository.existsByBarbeariaIdAndStatusIn(barbeariaId, status);
    }

    public boolean existsByBarbeiroIdAndDataHoraAgendamentoAndStatusIn(UUID barbeiroId, LocalDateTime dataHoraAgendamento, List<StatusAgendamento> status) {
        return agendamentoRepository.existsByBarbeiroIdAndDataHoraAgendamentoAndStatusIn(barbeiroId, dataHoraAgendamento, status);
    }
    
    public List<Agendamento> findByServicoId(UUID servicoId) {
        return agendamentoRepository.findByServicoId(servicoId);
    }
    
    public List<Agendamento> findByBarbeariaId(UUID barbeariaId) {
        return agendamentoRepository.findByBarbeariaId(barbeariaId);
    }
}