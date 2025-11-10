package com.fastcut.repositories;

import com.fastcut.entities.AvaliacaoBarbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AvaliacaoBarbeiroRepository extends JpaRepository<AvaliacaoBarbeiro, UUID> {
    
    boolean existsByAgendamentoId(UUID agendamentoId);
    
    boolean existsByBarbeiroId(UUID barbeiroId);
}