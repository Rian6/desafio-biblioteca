package com.desafio.domain.emprestimo.controller.request;

import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.domain.usuario.entity.Usuario;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class EmprestimoSaveRequest {
    private Long idUsuario;
    private Long idLivro;
    private LocalDateTime dataEmprestimo;

    public Emprestimo toEmprestimo(){
        Emprestimo emprestimo = new Emprestimo();

        Livro livro = new Livro();
        livro.setId(idLivro);
        emprestimo.setLivro(livro);

        Usuario usuario = new Usuario();
        usuario.setId(idUsuario);
        emprestimo.setUsuario(usuario);

        emprestimo.setDataEmprestimo(dataEmprestimo);
        return emprestimo;
    }
}
