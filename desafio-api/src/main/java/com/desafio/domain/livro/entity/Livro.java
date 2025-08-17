package com.desafio.domain.livro.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Table(name = "livro")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo")
    @NotBlank(message = "Nome é obrigatório")
    private String titulo;

    @Column(name = "autor")
    @NotBlank(message = "Autor é obrigatório")
    private String autor;

    @Column(name = "isbn")
    @NotBlank(message = "ISBN é obrigatório")
    private String isbn;

    @Column(name = "data_publicacao")
    @NotBlank(message = "Data de publicação é obrigatório")
    private Timestamp dataPublicacao;

    @Column(name = "categoria")
    @NotBlank(message = "Categoria é obrigatório")
    private String categoria;

    @Transient
    private boolean isRecomendado;
}

