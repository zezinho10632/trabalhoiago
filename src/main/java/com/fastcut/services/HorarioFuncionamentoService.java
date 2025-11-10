package com.fastcut.services;

import com.fastcut.entities.HorarioFuncionamento;
import com.fastcut.repositories.HorarioFuncionamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class HorarioFuncionamentoService {

    @Autowired
    private HorarioFuncionamentoRepository horarioFuncionamentoRepository;

    public Optional<HorarioFuncionamento> findById(UUID id) {
        return horarioFuncionamentoRepository.findById(id);
    }

    public List<HorarioFuncionamento> findAll() {
        return horarioFuncionamentoRepository.findAll();
    }

    public HorarioFuncionamento save(HorarioFuncionamento horarioFuncionamento) {
        return horarioFuncionamentoRepository.save(horarioFuncionamento);
    }

    public HorarioFuncionamento update(HorarioFuncionamento horarioFuncionamento) {
        return horarioFuncionamentoRepository.save(horarioFuncionamento);
    }

    public void delete(UUID id) {
        horarioFuncionamentoRepository.deleteById(id);
    }
}