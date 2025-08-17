package com.desafio.infrastructure.repository;

import com.desafio.domain.usuario.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IUsuarioRepository {
    Page<Usuario> listar(Pageable pageable);

    Optional<Usuario> buscarPorId(Long id);

    Usuario salvar(Usuario usuario);

    void deletar(Long id);
}