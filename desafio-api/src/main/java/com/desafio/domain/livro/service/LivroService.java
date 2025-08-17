package com.desafio.domain.livro.service;

import com.desafio.application.exceptions.ResourceNotFoundException;
import com.desafio.domain.livro.controller.request.LivroSaveRequest;
import com.desafio.domain.livro.controller.response.LivroGoogleBooksResponse;
import com.desafio.domain.livro.controller.response.LivroResponse;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.domain.livro.external.ILivroApi;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import com.desafio.infrastructure.repository.ILivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService {

    @Autowired
    private final ILivroRepository livroRepository;

    @Autowired
    private final IEmprestimoRepository emprestimoRepository;

    @Autowired
    private final ILivroApi livroApi;

    public Page<LivroResponse> listar(Pageable pageable) {
        Page<Livro> livros = livroRepository.listar(pageable);
        return livros.map(LivroResponse::fromEntity);
    }

    public List<LivroResponse> buscarLivrosComRecomendacao(Long usuarioId) {
        List<Object[]> results = livroRepository.findLivrosComRecomendacao(usuarioId);

        return results.stream().map(row -> {
            Livro livro = (Livro) row[0];
            Boolean isRecomendado = (Boolean) row[1];
            livro.setRecomendado(isRecomendado);

            return LivroResponse.fromEntity(livro);
        }).toList();
    }

    public List<LivroGoogleBooksResponse> buscarLivrosPorTitulo(String titulo) {
        return livroApi.buscarLivrosPorTitulo(titulo);
    }

    public LivroResponse buscarPorId(Long id) throws ResourceNotFoundException{
        Livro livro = livroRepository.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado com id " + id));
        return LivroResponse.fromEntity(livro);
    }

    public LivroResponse salvar(LivroSaveRequest livroRequest) {
        Livro livroSalvar = livroRequest.toLivro();
        Livro livroSalvo = livroRepository.salvar(livroSalvar);
        return LivroResponse.fromEntity(livroSalvo);
    }

    public LivroResponse atualizar(Long id, LivroSaveRequest livroAtualizado) {
        livroAtualizado.setId(id);
        Livro livro = livroAtualizado.toLivro();

        Livro livroSalvo = livroRepository.salvar(livro);
        return LivroResponse.fromEntity(livroSalvo);
    }

    public void deletar(Long id) throws IllegalStateException{
        boolean existeEmprestimo = emprestimoRepository.existsByLivroId(id);

        if (existeEmprestimo) {
            throw new IllegalStateException("Não é possível excluir o livro, pois ele está associado a um ou mais empréstimos.");
        }

        livroRepository.deletar(id);
    }
}
