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

import com.vinicius.entities.EntradaEstoque;
import com.vinicius.service.EntradaEstoqueService;

@RestController
@RequestMapping("/entradas")
@CrossOrigin(origins = "http://localhost:3000")
public class EntradaEstoqueController {

    @Autowired
    private EntradaEstoqueService service;

    @GetMapping
    public ResponseEntity<List<EntradaEstoque>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntradaEstoque> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EntradaEstoque> save(@RequestBody EntradaEstoque entrada) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(entrada));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntradaEstoque> update(@PathVariable Long id, @RequestBody EntradaEstoque entrada) {
        return service.update(id, entrada)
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
