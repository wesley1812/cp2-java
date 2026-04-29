package com.example.cp2_java_biblioteca.CP2.controller;

import com.example.cp2_java_biblioteca.CP2.DTO.FilmeDTO;
import com.example.cp2_java_biblioteca.CP2.model.Filme;
import com.example.cp2_java_biblioteca.CP2.service.FilmeService;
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
@RequestMapping("filmes")
public class FilmeController {

    private final Logger log = LoggerFactory.getLogger(getClass());

    @Autowired
    private FilmeService filmeService;

    @GetMapping
    public Page<Filme> findAll(Pageable pageable){
        log.info("Listando filmes com paginação");
        return filmeService.findAll(pageable);
    }

    @GetMapping("/buscar")
    public Page<Filme> buscarPorNome(
            @RequestParam String title,
            Pageable pageable) {
        return filmeService.findMovieByTitle(title, pageable);
    }

    @PostMapping
    public ResponseEntity<Filme> addFilme(@RequestBody FilmeDTO request){
        log.info("Convertendo DTO para Entity e salvando filme...");

        Filme filme = new Filme();
        BeanUtils.copyProperties(request, filme);

        var salvo = filmeService.saveFilme(filme);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(salvo);
    }

    @GetMapping("{id}")
    public ResponseEntity<Filme> getFilmeById(@PathVariable Long id){
        return filmeService.getFilmeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteFilme(@PathVariable Long id){
        filmeService.deleteFilme(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{id}")
    public ResponseEntity<Filme> updateFilme(@PathVariable Long id, @RequestBody FilmeDTO request){
        log.info("Atualizando filme com id {}", id);

        Filme filme = new Filme();
        BeanUtils.copyProperties(request, filme);

        Filme atualizado = filmeService.updateFilme(id, filme);
        return ResponseEntity.ok(atualizado);
    }
}