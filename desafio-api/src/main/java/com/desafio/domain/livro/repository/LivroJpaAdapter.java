package com.desafio.domain.livro.repository;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.infrastructure.repository.ILivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LivroJpaAdapter implements ILivroRepository {
    @Autowired ILivroJpaRepository livroJpaRepository;

    @Override
    public Page<Livro> listar(Pageable pageable) {
        return livroJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<Livro> buscarPorId(Long id) {
        return livroJpaRepository.findById(id);
    }

    @Override
    public Livro salvar(Livro livro) {
        return livroJpaRepository.save(livro);
    }

    @Override
    public void deletar(Long id) {
        livroJpaRepository.deleteById(id);
    }

    @Override
    public List<Object[]> findLivrosComRecomendacao(Long usuarioId) {
        return livroJpaRepository.findLivrosComRecomendacao(usuarioId);
    }
}
