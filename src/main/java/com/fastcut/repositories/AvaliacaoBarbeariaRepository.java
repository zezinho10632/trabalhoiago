package com.fastcut.repositories;

import com.fastcut.entities.AvaliacaoBarbearia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AvaliacaoBarbeariaRepository extends JpaRepository<AvaliacaoBarbearia, UUID> {
    
    boolean existsByAgendamentoId(UUID agendamentoId);
}