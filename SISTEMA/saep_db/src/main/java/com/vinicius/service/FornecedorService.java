package com.vinicius.service;

import com.vinicius.entities.Fornecedor;
import com.vinicius.repository.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository repository;

    public List<Fornecedor> findAll() {
        return repository.findAll();
    }

    public Optional<Fornecedor> findById(Long id) {
        return repository.findById(id);
    }

    public Fornecedor save(Fornecedor fornecedor) {
        return repository.save(fornecedor);
    }

    public Optional<Fornecedor> update(Long id, Fornecedor fornecedor) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNome(fornecedor.getNome());
                    existing.setTelefone(fornecedor.getTelefone());
                    return repository.save(existing);
                });
    }

    public boolean delete(Long id) {
        return repository.findById(id)
                .map(record -> {
                    repository.deleteById(id);
                    return true;
                })
                .orElse(false);
    }
}
