package com.example.cp2_java_biblioteca.CP2.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class FilmeDTO {
        private String titulo;
        private String diretor;
        private Integer anoLancamento;
        private Integer duracao;
        private Integer nota;
        private Boolean assistido;
    }
