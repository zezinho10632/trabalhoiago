package com.fastcut.repositories;

import com.fastcut.entities.FotoBarbearia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface FotoBarbeariaRepository extends JpaRepository<FotoBarbearia, UUID> {
    
    List<FotoBarbearia> findByBarbeariaId(UUID barbeariaId);
    
    @Query("SELECT f FROM FotoBarbearia f WHERE f.barbearia.id = :barbeariaId AND f.fotoPrincipal = true")
    Optional<FotoBarbearia> findFotoPrincipalByBarbeariaId(@Param("barbeariaId") UUID barbeariaId);
    
    @Query("SELECT f FROM FotoBarbearia f WHERE f.barbearia.id = :barbeariaId AND f.fotoPrincipal = true")
    List<FotoBarbearia> findAllFotosPrincipaisByBarbeariaId(@Param("barbeariaId") UUID barbeariaId);
}