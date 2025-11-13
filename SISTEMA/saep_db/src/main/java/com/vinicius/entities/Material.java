package com.vinicius.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "material")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Material {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false) 
    private String nome;
    
    @Column(nullable = false)
    private String categoria;
    
    @Column(nullable = false)
    private Integer quantidade;
    
    @Column(nullable = false, name = "unidade_medida")
    private String unidadeMedida;
    
    @Column(nullable = false, name = "data_validade")
    private String dataValidade;
}