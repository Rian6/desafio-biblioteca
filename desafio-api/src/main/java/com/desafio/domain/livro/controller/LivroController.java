package com.desafio.domain.livro.controller;

import com.desafio.application.exceptions.ResourceNotFoundException;
import com.desafio.domain.livro.controller.request.LivroSaveRequest;
import com.desafio.domain.livro.controller.response.LivroGoogleBooksResponse;
import com.desafio.domain.livro.controller.response.LivroResponse;
import com.desafio.domain.livro.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class LivroController {

    @Autowired
    private final LivroService livroService;

    @GetMapping
    public Page<LivroResponse> listar(Pageable pageable) {
        return livroService.listar(pageable);
    }

    @GetMapping("/recomendacao/{idUsuario}")
    public List<LivroResponse> listar(@PathVariable Long idUsuario) {
        return livroService.buscarLivrosComRecomendacao(idUsuario);
    }

    @GetMapping("/google-books")
    public List<LivroGoogleBooksResponse> listar(@RequestParam("titulo") String titulo) {
        return livroService.buscarLivrosPorTitulo(titulo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LivroResponse criar(@Valid @RequestBody LivroSaveRequest livroRequest) {
        return livroService.salvar(livroRequest);
    }

    @PutMapping("/{id}")
    public LivroResponse atualizar(@PathVariable Long id, @Valid @RequestBody LivroSaveRequest livroRequest) {
        return livroService.atualizar(id, livroRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) throws IllegalStateException{
        livroService.deletar(id);
    }
}
