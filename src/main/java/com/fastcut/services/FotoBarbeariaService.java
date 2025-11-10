package com.fastcut.services;

import com.fastcut.entities.FotoBarbearia;
import com.fastcut.repositories.FotoBarbeariaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class FotoBarbeariaService {

    @Autowired
    private FotoBarbeariaRepository fotoBarbeariaRepository;
    
    @Autowired
    private FileStorageService fileStorageService;

    public Optional<FotoBarbearia> findById(UUID id) {
        return fotoBarbeariaRepository.findById(id);
    }

    public List<FotoBarbearia> findAll() {
        return fotoBarbeariaRepository.findAll();
    }

    public FotoBarbearia save(FotoBarbearia fotoBarbearia) {
        return fotoBarbeariaRepository.save(fotoBarbearia);
    }

    public FotoBarbearia update(FotoBarbearia fotoBarbearia) {
        return fotoBarbeariaRepository.save(fotoBarbearia);
    }

    public void delete(UUID id) {
        // Buscar a foto antes de deletar para obter a URL do arquivo
        Optional<FotoBarbearia> fotoOpt = fotoBarbeariaRepository.findById(id);
        if (fotoOpt.isPresent()) {
            FotoBarbearia foto = fotoOpt.get();
            // Deletar arquivo físico primeiro
            fileStorageService.deleteFile(foto.getUrlFoto());
        }
        
        // Deletar registro do banco
        fotoBarbeariaRepository.deleteById(id);
    }

    public List<FotoBarbearia> findByBarbeariaId(UUID barbeariaId) {
        return fotoBarbeariaRepository.findByBarbeariaId(barbeariaId);
    }

    public Optional<FotoBarbearia> findFotoPrincipalByBarbeariaId(UUID barbeariaId) {
        return fotoBarbeariaRepository.findFotoPrincipalByBarbeariaId(barbeariaId);
    }

    public List<FotoBarbearia> findAllFotosPrincipaisByBarbeariaId(UUID barbeariaId) {
        return fotoBarbeariaRepository.findAllFotosPrincipaisByBarbeariaId(barbeariaId);
    }
}