package com.example.cp2_java_biblioteca.CP2.DTO;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LivroDTO {
    private String titulo;
    private String autor;
    private Integer anoPublicacao;
    private Integer numeroPaginas;
    private Integer nota;
    private Integer paginasLidas;
}
