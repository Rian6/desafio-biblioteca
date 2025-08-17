package com.desafio.domain.livro.external;

import com.desafio.domain.livro.controller.response.LivroGoogleBooksResponse;

import java.util.List;

public interface ILivroApi {
    List<LivroGoogleBooksResponse> buscarLivrosPorTitulo(String titulo);
}
