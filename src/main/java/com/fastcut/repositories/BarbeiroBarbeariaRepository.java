package com.fastcut.repositories;

import com.fastcut.entities.BarbeiroBarbearia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BarbeiroBarbeariaRepository extends JpaRepository<BarbeiroBarbearia, UUID> {
    
    boolean existsByBarbeiroIdAndBarbeariaIdAndAtivo(UUID barbeiroId, UUID barbeariaId, boolean ativo);
    
    boolean existsByBarbeariaIdAndAtivoTrue(UUID barbeariaId);
    
    BarbeiroBarbearia findByBarbeiroId(UUID barbeiroId);

    BarbeiroBarbearia findByBarbeiroIdAndBarbeariaId(UUID barbeiroId, UUID barbeariaId);
    
    List<BarbeiroBarbearia> findByBarbeariaId(UUID barbeariaId);
}