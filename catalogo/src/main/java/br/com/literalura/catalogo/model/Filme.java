package com.seuprojeto.literalura.model;

import jakarta.persistence.*;

@Entity
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String diretor;
    private String ano;
    private String genero;
    private Double nota;

    // Getters e Setters
}
