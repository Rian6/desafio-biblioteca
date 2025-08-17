package com.desafio.domain.usuario.repository;

import com.desafio.domain.usuario.entity.Usuario;
import com.desafio.infrastructure.repository.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioJpaAdapter implements IUsuarioRepository {
    @Autowired
    private IUsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Page<Usuario> listar(Pageable pageable) {
        return usuarioJpaRepository.findAll(pageable);
    }

    @Override
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioJpaRepository.findById(id);
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        return usuarioJpaRepository.save(usuario);
    }

    @Override
    public void deletar(Long id) {
        usuarioJpaRepository.deleteById(id);
    }
}
