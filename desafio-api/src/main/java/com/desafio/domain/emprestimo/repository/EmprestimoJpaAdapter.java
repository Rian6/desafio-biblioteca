package com.desafio.domain.emprestimo.repository;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmprestimoJpaAdapter implements IEmprestimoRepository {
    @Autowired
    private IEmprestimoJpaRepository emprestimoJpaRepository;

    @Override
    public Page<Emprestimo> listar(Pageable pageable) {
        return emprestimoJpaRepository.findAll(pageable);
    }

    @Override
    public void devolverLivro(Emprestimo emprestimo) {
        emprestimoJpaRepository.save(emprestimo);
    }

    @Override
    public void salvar(Emprestimo emprestimo) {
        emprestimoJpaRepository.save(emprestimo);
    }

    @Override
    public Emprestimo findById(Long id) {
        return emprestimoJpaRepository.findById(id).orElse(null);
    }

    @Override
    public List<Emprestimo> findEmprestimosAtivosByLivro(String livroId) {
        return emprestimoJpaRepository.findEmprestimosAtivosByLivro(livroId);
    }

    @Override
    public boolean existsByLivroId(Long livroId) {
        return emprestimoJpaRepository.existsByLivroId(livroId);
    }

    @Override
    public boolean existsByUsuarioId(Long usuarioId) {
        return emprestimoJpaRepository.existsByUsuarioId(usuarioId);
    }
}
