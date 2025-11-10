package com.fastcut.services;

import com.fastcut.entities.BarbeiroBarbearia;
import com.fastcut.repositories.BarbeiroBarbeariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BarbeiroBarbeariaService {

    @Autowired
    private BarbeiroBarbeariaRepository barbeiroBarbeariaRepository;

    public Optional<BarbeiroBarbearia> findById(UUID id) {
        return barbeiroBarbeariaRepository.findById(id);
    }

    public List<BarbeiroBarbearia> findAll() {
        return barbeiroBarbeariaRepository.findAll();
    }

    public BarbeiroBarbearia save(BarbeiroBarbearia barbeiroBarbearia) {
        return barbeiroBarbeariaRepository.save(barbeiroBarbearia);
    }

    public BarbeiroBarbearia update(BarbeiroBarbearia barbeiroBarbearia) {
        return barbeiroBarbeariaRepository.save(barbeiroBarbearia);
    }

    public void delete(UUID id) {
        barbeiroBarbeariaRepository.deleteById(id);
    }

    public boolean existsByBarbeiroIdAndBarbeariaIdAndAtivo(UUID barbeiroId, UUID barbeariaId, boolean ativo) {
        return barbeiroBarbeariaRepository.existsByBarbeiroIdAndBarbeariaIdAndAtivo(barbeiroId, barbeariaId, ativo);
    }

    public boolean existsByBarbeariaIdAndAtivoTrue(UUID barbeariaId) {
        return barbeiroBarbeariaRepository.existsByBarbeariaIdAndAtivoTrue(barbeariaId);
    }

    public BarbeiroBarbearia findByBarbeiroId(UUID barbeiroId) {
        return barbeiroBarbeariaRepository.findByBarbeiroId(barbeiroId);
    }

    public BarbeiroBarbearia findByBarbeiroIdAndBarbeariaId(UUID barbeiroId, UUID barbeariaId) {
        return barbeiroBarbeariaRepository.findByBarbeiroIdAndBarbeariaId(barbeiroId, barbeariaId);
    }

    public List<BarbeiroBarbearia> findByBarbeariaId(UUID barbeariaId) {
        return barbeiroBarbeariaRepository.findByBarbeariaId(barbeariaId);
    }
}