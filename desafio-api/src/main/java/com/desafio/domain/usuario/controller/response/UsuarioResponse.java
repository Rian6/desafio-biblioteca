package com.desafio.domain.usuario.controller.response;

import com.desafio.domain.usuario.entity.Usuario;
import java.time.LocalDateTime;

public record UsuarioResponse(Long id, String nome, String email, LocalDateTime dataCadastro, String telefone) {

    public static UsuarioResponse fromEntity(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getDataCadastro(),
                usuario.getTelefone()
        );
    }
}
