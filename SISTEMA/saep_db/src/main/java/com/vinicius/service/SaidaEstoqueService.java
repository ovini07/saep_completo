package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.SaidaEstoque;
import com.vinicius.repository.SaidaEstoqueRepository;

@Service
public class SaidaEstoqueService {

    @Autowired
    private SaidaEstoqueRepository repository;

    public List<SaidaEstoque> findAll() {
        return repository.findAll();
    }

    public Optional<SaidaEstoque> findById(Long id) {
        return repository.findById(id);
    }

    public SaidaEstoque save(SaidaEstoque saidaEstoque) {
        return repository.save(saidaEstoque);
    }

    public Optional<SaidaEstoque> update(Long id, SaidaEstoque saidaEstoque) {
        return repository.findById(id).map(existing -> {
            saidaEstoque.setId(id);
            return repository.save(saidaEstoque);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
