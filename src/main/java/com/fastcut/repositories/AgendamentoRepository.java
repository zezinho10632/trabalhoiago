package com.fastcut.repositories;

import com.fastcut.entities.Agendamento;
import com.fastcut.enums.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, UUID> {
    
    boolean existsByBarbeiroIdAndDataHoraAgendamentoAndStatusInAndIdNot(
            UUID barbeiroId, 
            LocalDateTime dataHoraAgendamento, 
            List<StatusAgendamento> status, 
            UUID id);
    
    boolean existsByServicoIdAndStatusIn(UUID servicoId, List<StatusAgendamento> status);
    
    boolean existsByBarbeiroId(UUID barbeiroId);
    
    boolean existsByBarbeiroIdAndStatusIn(UUID barbeiroId, List<StatusAgendamento> status);
    
    boolean existsByBarbeariaIdAndStatusIn(UUID barbeariaId, List<StatusAgendamento> status);
    
    boolean existsByBarbeiroIdAndDataHoraAgendamentoAndStatusIn(UUID barbeiroId, LocalDateTime dataHoraAgendamento, List<StatusAgendamento> status);
    
    List<Agendamento> findByServicoId(UUID servicoId);
    
    List<Agendamento> findByBarbeariaId(UUID barbeariaId);
}