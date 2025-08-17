package com.desafio.domain.emprestimo.entity;

import com.desafio.domain.emprestimo.enums.Status;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.domain.usuario.entity.Usuario;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "emprestimo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    @NotNull(message = "Usuário é obrigatório")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "livro_id", nullable = false)
    @NotNull(message = "Livro é obrigatório")
    private Livro livro;

    @Column(name = "data_emprestimo", nullable = false)
    @NotNull(message = "Data de empréstimo é obrigatória")
    private LocalDateTime dataEmprestimo;

    @Column(name = "data_devolucao")
    private LocalDateTime dataDevolucao;

    @Column(nullable = false)
    @NotNull(message = "Status é obrigatório")
    @Enumerated(EnumType.STRING)
    private Status status;
}
