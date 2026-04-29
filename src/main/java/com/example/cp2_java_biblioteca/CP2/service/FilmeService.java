package com.example.cp2_java_biblioteca.CP2.service;

import com.example.cp2_java_biblioteca.CP2.model.Filme;
import com.example.cp2_java_biblioteca.CP2.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;

    public Page<Filme> findAll(Pageable pageable) {
        return filmeRepository.findAll(pageable);
    }

    public Page<Filme> findMovieByTitle(String title, Pageable pageable) {
        return filmeRepository.findByTituloContaining(title, pageable);
    }

        public Optional<Filme> getFilmeById(Long id) {
        return filmeRepository.findById(id);
    }

    public Filme saveFilme(Filme filme) {
        return filmeRepository.save(filme);
    }

    public void deleteFilme(Long id) {
        filmeRepository.deleteById(id);
    }

    public Filme updateFilme(Long id, Filme filme) {
        if (filmeRepository.existsById(id)) {
            filme.setId(id);
            return filmeRepository.save(filme);
        }
        return null;
    }
}