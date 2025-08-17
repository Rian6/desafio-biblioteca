package com.desafio.domain.livro.external.response;

import java.util.List;

public record GoogleBooksResponse(
            List<Volume> items
) {
    public record Volume(
            String id,
            VolumeInfo volumeInfo
    ) {
        public record VolumeInfo(
                String title,
                List<String> authors,
                String publishedDate,
                List<IndustryIdentifier> industryIdentifiers,
                List<String> categories
        ) {
            public record IndustryIdentifier(String type, String identifier) {}
        }
    }
}
