package com.desafio.domain.livro.repository;

import com.desafio.domain.livro.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ILivroJpaRepository extends JpaRepository<Livro, Long> {
    @Query("""
    SELECT l,
           CASE 
             WHEN l.categoria IN (
                 SELECT DISTINCT li.categoria
                 FROM Emprestimo e
                 JOIN e.livro li
                 WHERE e.usuario.id = :usuarioId
             )
             AND l.id NOT IN (
                 SELECT li2.id
                 FROM Emprestimo e2
                 JOIN e2.livro li2
                 WHERE e2.usuario.id = :usuarioId
             )
             THEN true ELSE false
           END as isRecomendado
    FROM Livro l
    ORDER BY isRecomendado DESC, l.titulo ASC
""")
    List<Object[]> findLivrosComRecomendacao(@Param("usuarioId") Long usuarioId);
}
