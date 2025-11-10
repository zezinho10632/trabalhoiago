package com.fastcut.services;

import com.fastcut.entities.AvaliacaoBarbeiro;
import com.fastcut.repositories.AvaliacaoBarbeiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AvaliacaoBarbeiroService {

    @Autowired
    private AvaliacaoBarbeiroRepository avaliacaoBarbeiroRepository;

    public Optional<AvaliacaoBarbeiro> findById(UUID id) {
        return avaliacaoBarbeiroRepository.findById(id);
    }

    public List<AvaliacaoBarbeiro> findAll() {
        return avaliacaoBarbeiroRepository.findAll();
    }

    public AvaliacaoBarbeiro save(AvaliacaoBarbeiro avaliacaoBarbeiro) {
        return avaliacaoBarbeiroRepository.save(avaliacaoBarbeiro);
    }

    public AvaliacaoBarbeiro update(AvaliacaoBarbeiro avaliacaoBarbeiro) {
        return avaliacaoBarbeiroRepository.save(avaliacaoBarbeiro);
    }

    public void delete(UUID id) {
        avaliacaoBarbeiroRepository.deleteById(id);
    }

    public boolean existsByBarbeiroId(UUID barbeiroId) {
        return avaliacaoBarbeiroRepository.existsByBarbeiroId(barbeiroId);
    }

    public boolean existsByAgendamentoId(UUID agendamentoId) {
        return avaliacaoBarbeiroRepository.existsByAgendamentoId(agendamentoId);
    }
}