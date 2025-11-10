package com.fastcut.repositories;

import com.fastcut.entities.Barbearia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BarbeariaRepository extends JpaRepository<Barbearia, UUID> {
    
    boolean existsByNomeAndCidadeAndEstadoAndIdNot(String nome, String cidade, String estado, UUID id);
    
    boolean existsByNomeAndCidadeAndEstado(String nome, String cidade, String estado);
}