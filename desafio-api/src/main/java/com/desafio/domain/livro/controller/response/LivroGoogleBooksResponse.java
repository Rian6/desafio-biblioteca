package com.desafio.domain.livro.controller.response;

import com.desafio.domain.livro.external.response.GoogleBooksResponse;

import java.util.Optional;

public record LivroGoogleBooksResponse(
        String id,
        String titulo,
        String autor,
        String dataPublicacao,
        String isbn,
        String categoria
) {
    public static LivroGoogleBooksResponse fromVolume(GoogleBooksResponse.Volume volume) {
        String isbn = null;
        if (volume.volumeInfo().industryIdentifiers() != null) {
            var isbnEntry = volume.volumeInfo().industryIdentifiers().stream()
                    .filter(i -> i.type().startsWith("ISBN"))
                    .findFirst();
            if (isbnEntry.isPresent()) isbn = isbnEntry.get().identifier();
        }

        return new LivroGoogleBooksResponse(
                volume.id(),
                volume.volumeInfo().title(),
                Optional.ofNullable(volume.volumeInfo().authors())
                        .map(list -> String.join(", ", list))
                        .orElse(""),
                volume.volumeInfo().publishedDate(),
                isbn,
                Optional.ofNullable(volume.volumeInfo().categories())
                        .map(list -> String.join(", ", list))
                        .orElse("")
        );
    }
}

