package com.desafio.infrastructure.repository;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.livro.entity.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ILivroRepository {
    Page<Livro> listar(Pageable pageable);

    Optional<Livro> buscarPorId(Long id);

    Livro salvar(Livro livro);

    void deletar(Long id);

    List<Object[]> findLivrosComRecomendacao(Long usuarioId);
}
