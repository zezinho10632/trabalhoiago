package com.fastcut.services;

import com.fastcut.entities.FotoBarbeiro;
import com.fastcut.repositories.FotoBarbeiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FotoBarbeiroService {

    @Autowired
    private FotoBarbeiroRepository fotoBarbeiroRepository;

    public Optional<FotoBarbeiro> findById(UUID id) {
        return fotoBarbeiroRepository.findById(id);
    }

    public List<FotoBarbeiro> findAll() {
        return fotoBarbeiroRepository.findAll();
    }

    public FotoBarbeiro save(FotoBarbeiro fotoBarbeiro) {
        return fotoBarbeiroRepository.save(fotoBarbeiro);
    }

    public FotoBarbeiro update(FotoBarbeiro fotoBarbeiro) {
        return fotoBarbeiroRepository.save(fotoBarbeiro);
    }

    public void delete(UUID id) {
        fotoBarbeiroRepository.deleteById(id);
    }
}