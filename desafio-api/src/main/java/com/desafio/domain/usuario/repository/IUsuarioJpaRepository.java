package com.desafio.domain.usuario.repository;

import com.desafio.domain.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUsuarioJpaRepository extends JpaRepository<Usuario, Long> {
}
