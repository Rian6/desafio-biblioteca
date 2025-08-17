package com.desafio.domain.livro.external;

import com.desafio.domain.livro.controller.response.LivroGoogleBooksResponse;
import com.desafio.domain.livro.external.response.GoogleBooksResponse;
import com.desafio.infrastructure.http.HttpClientBuilder;
import com.desafio.infrastructure.http.IHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LivroApiAdapter implements ILivroApi {

    @Value("${api.url-api-google-books}")
    private String urlApiLivro;

    private final IHttpClient httpClient;

    public LivroApiAdapter() {
        this.httpClient = HttpClientBuilder.create()
                .baseUrl(urlApiLivro)
                .timeout(5000)
                .followRedirects(true)
                .build();
    }

    @Override
    public List<LivroGoogleBooksResponse> buscarLivrosPorTitulo(String titulo) {
        GoogleBooksResponse response = httpClient.get("https://www.googleapis.com/books/v1/volumes?q=" + titulo, GoogleBooksResponse.class);

        if (response.items() == null) return List.of();

        return response.items().stream()
                .map(LivroGoogleBooksResponse::fromVolume)
                .toList();
    }
}