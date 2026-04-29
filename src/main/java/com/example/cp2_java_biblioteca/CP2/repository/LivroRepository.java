package com.example.cp2_java_biblioteca.CP2.repository;

import com.example.cp2_java_biblioteca.CP2.model.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Page<Livro> findAll (Pageable page);

    Page<Livro> findByTituloContaining(String titulo, Pageable pageable);

}
