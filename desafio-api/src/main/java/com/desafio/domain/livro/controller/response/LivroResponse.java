package com.desafio.domain.livro.controller.response;

import com.desafio.domain.livro.entity.Livro;

import java.sql.Timestamp;

public record LivroResponse(Long id, String titulo, String autor, String isbn, Timestamp dataPublicacao, String categoria, boolean isRecomendado) {

    public static LivroResponse fromEntity(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getIsbn(),
                livro.getDataPublicacao(),
                livro.getCategoria(),
                livro.isRecomendado()
        );
    }
}
