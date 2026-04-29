package com.example.cp2_java_biblioteca.CP2.service;

import com.example.cp2_java_biblioteca.CP2.model.Livro;
import com.example.cp2_java_biblioteca.CP2.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public Page<Livro> findAll(Pageable pageable) {
        return livroRepository.findAll(pageable);
    }

    public Page<Livro> findBookByTitle(String title, Pageable pageable) {
        return livroRepository.findByTituloContaining(title, pageable);
    }

    public Optional<Livro> getLivroById(Long id) {
        return livroRepository.findById(id);
    }

    public Livro saveLivro(Livro livro) {
        return livroRepository.save(livro);
    }

    public void deleteLivro(Long id) {
        livroRepository.deleteById(id);
    }

    public Livro updateLivro(Long id, Livro livro) {
        if (livroRepository.existsById(id)) {
            livro.setId(id);
            return livroRepository.save(livro);
        }
        return null;
    }
}