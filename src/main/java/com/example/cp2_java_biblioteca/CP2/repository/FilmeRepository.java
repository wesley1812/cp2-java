package com.example.cp2_java_biblioteca.CP2.repository;

import com.example.cp2_java_biblioteca.CP2.model.Filme;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

    Page<Filme> findAll(Pageable page);

    Page<Filme> findByTituloContaining(String titulo, Pageable pageable);
}
