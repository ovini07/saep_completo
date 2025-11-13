package com.vinicius.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vinicius.entities.Material;
import com.vinicius.repository.MaterialRepository;

@Service
public class MaterialService {

    @Autowired
    private MaterialRepository repository;

    public List<Material> findAll() {
        return repository.findAll();
    }

    public Optional<Material> findById(Long id) {
        return repository.findById(id);
    }

    public Material save(Material material) {
        return repository.save(material);
    }

    public Optional<Material> update(Long id, Material material) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setNome(material.getNome());
                    existing.setCategoria(material.getCategoria());
                    existing.setQuantidade(material.getQuantidade());
                    existing.setUnidadeMedida(material.getUnidadeMedida());
                    existing.setDataValidade(material.getDataValidade());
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