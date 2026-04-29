package com.example.cp2_java_biblioteca.CP2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Livro {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String autor;
    private Integer anoPublicacao;
    private Integer numeroPaginas; // Número de páginas do livro
    private Integer nota; // Nota de avaliação (1 a 10)
    private Integer paginasLidas; // Número de páginas lidas até o momento
}
