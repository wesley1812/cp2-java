package com.example.cp2_java_biblioteca.CP2.controller;

import com.example.cp2_java_biblioteca.CP2.DTO.LivroDTO;
import com.example.cp2_java_biblioteca.CP2.model.Livro;
import com.example.cp2_java_biblioteca.CP2.service.LivroService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("livros")
public class LivroController {

    private final Logger log = LoggerFactory.getLogger(getClass());

    @Autowired
    private LivroService livroService;

    @GetMapping
    public Page<Livro> findAll(Pageable pageable){
        log.info("Listando livros com paginação");
        return livroService.findAll(pageable);
    }

    @GetMapping("/buscar")
    public Page<Livro> buscarPorNome(
            @RequestParam String title,
            Pageable pageable) {
        return livroService.findBookByTitle(title, pageable);
    }

    @PostMapping
    public ResponseEntity<Livro> addLivro(@RequestBody LivroDTO request){
        log.info("Convertendo DTO para Entity e salvando livro...");

        Livro livro = new Livro();
        BeanUtils.copyProperties(request, livro);

        var salvo = livroService.saveLivro(livro);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(salvo);
    }

    @GetMapping("{id}")
    public ResponseEntity<Livro> getLivroById(@PathVariable Long id){
        return livroService.getLivroById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteLivro(@PathVariable Long id){
        livroService.deleteLivro(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Livro> updateLivro(@PathVariable Long id, @RequestBody LivroDTO request){
        log.info("Atualizando livro com id {}", id);

        Livro livro = new Livro();
        BeanUtils.copyProperties(request, livro);

        Livro atualizado = livroService.updateLivro(id, livro);
        return ResponseEntity.ok(atualizado);
    }
}