package com.desafio.domain.livro.controller.request;

import com.desafio.domain.livro.entity.Livro;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class LivroSaveRequest {
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String titulo;

    @NotBlank(message = "Autor é obrigatório")
    private String autor;

    @NotBlank(message = "ISBN é obrigatório")
    private String isbn;

    @NotBlank(message = "Data de publicação é obrigatório")
    private Timestamp dataPublicacao;

    @NotBlank(message = "Categoria é obrigatório")
    private String categoria;

    public Livro toLivro(){
        Livro livro = new Livro();
        livro.setId(id);
        livro.setTitulo(titulo);
        livro.setAutor(autor);
        livro.setIsbn(isbn);
        livro.setDataPublicacao(dataPublicacao);
        livro.setCategoria(categoria);
        return livro;
    }
}
