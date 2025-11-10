package com.fastcut.services;

import com.fastcut.entities.Servico;
import com.fastcut.repositories.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServicoService {

    @Autowired
    private ServicoRepository servicoRepository;

    public Optional<Servico> findById(UUID id) {
        return servicoRepository.findById(id);
    }

    public List<Servico> findAll() {
        return servicoRepository.findAll();
    }

    public List<Servico> findByBarbeariaId(UUID barbeariaId) {
        return servicoRepository.findByBarbeariaId(barbeariaId);
    }

    public Servico save(Servico servico) {
        return servicoRepository.save(servico);
    }

    public Servico update(Servico servico) {
        return servicoRepository.save(servico);
    }

    public void delete(UUID id) {
        servicoRepository.deleteById(id);
    }

    public boolean existsByBarbeariaIdAndNome(UUID barbeariaId, String nome) {
        return servicoRepository.existsByBarbeariaIdAndNome(barbeariaId, nome);
    }

    public boolean existsByBarbeariaIdAndNomeAndIdNot(UUID barbeariaId, String nome, UUID id) {
        return servicoRepository.existsByBarbeariaIdAndNomeAndIdNot(barbeariaId, nome, id);
    }

    public boolean existsByBarbeariaIdAndAtivoTrue(UUID barbeariaId) {
        return servicoRepository.existsByBarbeariaIdAndAtivoTrue(barbeariaId);
    }
}