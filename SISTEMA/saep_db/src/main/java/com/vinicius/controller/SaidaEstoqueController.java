package com.vinicius.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vinicius.entities.SaidaEstoque;
import com.vinicius.service.SaidaEstoqueService;

@RestController
@RequestMapping("/saidas")
@CrossOrigin(origins = "http://localhost:3000")
public class SaidaEstoqueController {

    @Autowired
    private SaidaEstoqueService service;

    @GetMapping
    public ResponseEntity<List<SaidaEstoque>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaidaEstoque> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SaidaEstoque> save(@RequestBody SaidaEstoque saida) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(saida));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SaidaEstoque> update(@PathVariable Long id, @RequestBody SaidaEstoque saida) {
        return service.update(id, saida)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
