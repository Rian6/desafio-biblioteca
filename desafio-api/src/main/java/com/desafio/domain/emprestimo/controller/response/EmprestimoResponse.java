package com.desafio.domain.emprestimo.controller.response;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.emprestimo.enums.Status;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.domain.usuario.entity.Usuario;
import java.time.LocalDateTime;

public record EmprestimoResponse(Long id, Usuario usuario, Livro livro, LocalDateTime dataEmprestimo, LocalDateTime dataDevolucao, Status status) {

    public static EmprestimoResponse fromEntity(Emprestimo emprestimo) {
        return new EmprestimoResponse(
                emprestimo.getId(),
                emprestimo.getUsuario(),
                emprestimo.getLivro(),
                emprestimo.getDataEmprestimo(),
                emprestimo.getDataDevolucao(),
                emprestimo.getStatus()
        );
    }
}
