package com.desafio.domain.usuario.service;

import com.desafio.domain.usuario.controller.request.UsuarioSaveRequest;
import com.desafio.domain.usuario.controller.response.UsuarioResponse;
import com.desafio.domain.usuario.entity.Usuario;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import com.desafio.infrastructure.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    @Autowired
    private final IUsuarioRepository usuarioRepository;

    @Autowired
    private final IEmprestimoRepository emprestimoRepository;

    public Page<UsuarioResponse> listar(Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.listar(pageable);
        return usuarios.map(UsuarioResponse::fromEntity);
    }

    public UsuarioResponse salvar(UsuarioSaveRequest usuarioRequest) {
        Usuario usuarioSalvar = usuarioRequest.toUsuario();
        Usuario usuarioSalvo = usuarioRepository.salvar(usuarioSalvar);
        return UsuarioResponse.fromEntity(usuarioSalvo);
    }

    public UsuarioResponse atualizar(Long id, UsuarioSaveRequest usuarioAtualizado) {
        Optional<Usuario> usuarioBanco = usuarioRepository.buscarPorId(id);
        LocalDateTime dataCriacaoUsuario = usuarioBanco.orElse(new Usuario()).getDataCadastro();

        Usuario usuario = usuarioAtualizado.toUsuario();
        usuario.setDataCadastro(dataCriacaoUsuario);
        usuario.setId(id);

        Usuario usuarioSalvo = usuarioRepository.salvar(usuario);
        return UsuarioResponse.fromEntity(usuarioSalvo);
    }

    public void deletar(Long id) {
        boolean existeEmprestimo = emprestimoRepository.existsByUsuarioId(id);

        if (existeEmprestimo) {
            throw new IllegalStateException("Não é possível excluir o usuário, pois ele está associado a um ou mais empréstimos.");
        }

        usuarioRepository.deletar(id);
    }
}
