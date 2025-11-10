package com.fastcut.services;

import com.fastcut.entities.AvaliacaoBarbearia;
import com.fastcut.repositories.AvaliacaoBarbeariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AvaliacaoBarbeariaService {

    @Autowired
    private AvaliacaoBarbeariaRepository avaliacaoBarbeariaRepository;

    public Optional<AvaliacaoBarbearia> findById(UUID id) {
        return avaliacaoBarbeariaRepository.findById(id);
    }

    public List<AvaliacaoBarbearia> findAll() {
        return avaliacaoBarbeariaRepository.findAll();
    }

    public AvaliacaoBarbearia save(AvaliacaoBarbearia avaliacaoBarbearia) {
        return avaliacaoBarbeariaRepository.save(avaliacaoBarbearia);
    }

    public AvaliacaoBarbearia update(AvaliacaoBarbearia avaliacaoBarbearia) {
        return avaliacaoBarbeariaRepository.save(avaliacaoBarbearia);
    }

    public void delete(UUID id) {
        avaliacaoBarbeariaRepository.deleteById(id);
    }

    public boolean existsByAgendamentoId(UUID agendamentoId) {
        return avaliacaoBarbeariaRepository.existsByAgendamentoId(agendamentoId);
    }
}