package com.desafio.infrastructure.repository;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface IEmprestimoRepository{
    Page<Emprestimo> listar(Pageable pageable);

    void devolverLivro(Emprestimo emprestimo);

    void salvar(Emprestimo emprestimo);
    Emprestimo findById(Long id);

    List<Emprestimo> findEmprestimosAtivosByLivro(String livroId);

    boolean existsByLivroId(Long livroId);

    boolean existsByUsuarioId(Long usuarioId);
}
