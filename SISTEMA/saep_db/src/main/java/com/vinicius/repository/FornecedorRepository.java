package com.vinicius.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinicius.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {}
