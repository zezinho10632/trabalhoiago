package com.fastcut.repositories;

import com.fastcut.entities.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, UUID> {
    
    List<Servico> findByBarbeariaId(UUID barbeariaId);
    
    boolean existsByBarbeariaIdAndAtivoTrue(UUID barbeariaId);
    
    boolean existsByNomeAndBarbeariaIdAndIdNot(String nome, UUID barbeariaId, UUID id);
    
    boolean existsByBarbeariaIdAndNome(UUID barbeariaId, String nome);
    
    boolean existsByBarbeariaIdAndNomeAndIdNot(UUID barbeariaId, String nome, UUID id);
}