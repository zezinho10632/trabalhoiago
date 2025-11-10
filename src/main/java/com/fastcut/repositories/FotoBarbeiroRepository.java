package com.fastcut.repositories;

import com.fastcut.entities.FotoBarbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FotoBarbeiroRepository extends JpaRepository<FotoBarbeiro, UUID> {
}