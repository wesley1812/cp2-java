package com.example.cp2_java_biblioteca.CP2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String diretor;
    private Integer anoLancamento;
    private Integer duracao; // Duração em minutos
    private Integer nota; // Nota de avaliação (1 a 10)
    private Boolean assistido; // Indica se o filme já foi assistido ou não
}
