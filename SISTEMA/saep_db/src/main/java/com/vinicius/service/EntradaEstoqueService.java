package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.EntradaEstoque;
import com.vinicius.repository.EntradaEstoqueRepository;

@Service
public class EntradaEstoqueService {

    @Autowired
    private EntradaEstoqueRepository repository;

    public List<EntradaEstoque> findAll() {
        return repository.findAll();
    }

    public Optional<EntradaEstoque> findById(Long id) {
        return repository.findById(id);
    }

    public EntradaEstoque save(EntradaEstoque entradaEstoque) {
        return repository.save(entradaEstoque);
    }

    public Optional<EntradaEstoque> update(Long id, EntradaEstoque entradaEstoque) {
        return repository.findById(id).map(existing -> {
            entradaEstoque.setId(id);
            return repository.save(entradaEstoque);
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
