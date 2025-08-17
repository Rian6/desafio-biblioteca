package com.desafio.domain.usuario.service;

import com.desafio.domain.usuario.controller.request.UsuarioSaveRequest;
import com.desafio.domain.usuario.controller.response.UsuarioResponse;
import com.desafio.domain.usuario.entity.Usuario;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import com.desafio.infrastructure.repository.IUsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServiceTest {

    @InjectMocks
    private UsuarioService usuarioService;

    @Mock
    private IUsuarioRepository usuarioRepository;

    @Mock
    private IEmprestimoRepository emprestimoRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void listar_deveRetornarPaginaDeUsuarios() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNome("Rian");
        usuario.setEmail("rian@example.com");

        Page<Usuario> page = new PageImpl<>(List.of(usuario));
        when(usuarioRepository.listar(any(Pageable.class))).thenReturn(page);

        Page<UsuarioResponse> result = usuarioService.listar(Pageable.unpaged());

        assertEquals(1, result.getContent().size());
        assertEquals("Rian", result.getContent().get(0).nome());
    }

    @Test
    void salvar_deveRetornarUsuarioResponse() {
        UsuarioSaveRequest request = new UsuarioSaveRequest();
        request.setNome("Rian");
        request.setEmail("rian@example.com");

        Usuario saved = request.toUsuario();
        saved.setId(1L);

        when(usuarioRepository.salvar(any(Usuario.class))).thenReturn(saved);

        UsuarioResponse response = usuarioService.salvar(request);

        assertEquals(1L, response.id());
        assertEquals("Rian", response.nome());
        verify(usuarioRepository, times(1)).salvar(any(Usuario.class));
    }

    @Test
    void atualizar_deveManterDataCriacao() {
        Long id = 1L;
        UsuarioSaveRequest request = new UsuarioSaveRequest();
        request.setNome("Rian Updated");
        request.setEmail("rian_updated@example.com");

        Usuario existing = new Usuario();
        existing.setId(id);
        existing.setDataCadastro(LocalDateTime.of(2023, 1, 1, 12, 0));

        when(usuarioRepository.buscarPorId(id)).thenReturn(Optional.of(existing));

        Usuario updated = request.toUsuario();
        updated.setId(id);
        updated.setDataCadastro(existing.getDataCadastro());

        when(usuarioRepository.salvar(any(Usuario.class))).thenReturn(updated);

        UsuarioResponse response = usuarioService.atualizar(id, request);

        assertEquals(existing.getDataCadastro(), updated.getDataCadastro());
        assertEquals("Rian Updated", response.nome());
        verify(usuarioRepository, times(1)).salvar(any(Usuario.class));
    }

    @Test
    void deletar_comEmprestimoExistente_deveLancarException() {
        Long id = 1L;
        when(emprestimoRepository.existsByUsuarioId(id)).thenReturn(true);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> usuarioService.deletar(id));
        assertEquals("Não é possível excluir o usuário, pois ele está associado a um ou mais empréstimos.", exception.getMessage());
        verify(usuarioRepository, never()).deletar(anyLong());
    }

    @Test
    void deletar_semEmprestimoExistente_deveChamarRepository() {
        Long id = 1L;
        when(emprestimoRepository.existsByUsuarioId(id)).thenReturn(false);

        usuarioService.deletar(id);

        verify(usuarioRepository, times(1)).deletar(id);
    }
}
