package com.desafio.domain.emprestimo.repository;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEmprestimoJpaRepository extends JpaRepository<Emprestimo, Long> {

    @Query("SELECT e FROM Emprestimo e " +
            "WHERE e.livro.id = :livroId " +
            "AND e.status = 'EMPRESTADO'")
    List<Emprestimo> findEmprestimosAtivosByLivro(@Param("livroId") String livroId);

    boolean existsByLivroId(Long livroId);

    boolean existsByUsuarioId(Long usuarioId);
}
