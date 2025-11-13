package com.vinicius.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vinicius.entities.Material;

public interface MaterialRepository extends JpaRepository<Material, Long> {}
