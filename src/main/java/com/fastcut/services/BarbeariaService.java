package com.fastcut.services;

import com.fastcut.entities.Barbearia;
import com.fastcut.repositories.BarbeariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BarbeariaService {

    @Autowired
    private BarbeariaRepository barbeariaRepository;

    public Optional<Barbearia> findById(UUID id) {
        return barbeariaRepository.findById(id);
    }

    public List<Barbearia> findAll() {
        return barbeariaRepository.findAll();
    }

    public Barbearia save(Barbearia barbearia) {
        return barbeariaRepository.save(barbearia);
    }

    public Barbearia update(Barbearia barbearia) {
        return barbeariaRepository.save(barbearia);
    }

    public void delete(UUID id) {
        barbeariaRepository.deleteById(id);
    }

    public boolean existsByNomeAndCidadeAndEstado(String nome, String cidade, String estado) {
        return barbeariaRepository.existsByNomeAndCidadeAndEstado(nome, cidade, estado);
    }

    public boolean existsByNomeAndCidadeAndEstadoAndIdNot(String nome, String cidade, String estado, UUID id) {
        return barbeariaRepository.existsByNomeAndCidadeAndEstadoAndIdNot(nome, cidade, estado, id);
    }
}