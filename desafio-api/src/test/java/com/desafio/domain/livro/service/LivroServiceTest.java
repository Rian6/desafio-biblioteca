package com.desafio.domain.livro.service;

import com.desafio.application.exceptions.ResourceNotFoundException;
import com.desafio.domain.livro.controller.request.LivroSaveRequest;
import com.desafio.domain.livro.controller.response.LivroGoogleBooksResponse;
import com.desafio.domain.livro.controller.response.LivroResponse;
import com.desafio.domain.livro.entity.Livro;
import com.desafio.domain.livro.external.ILivroApi;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import com.desafio.infrastructure.repository.ILivroRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LivroServiceTest {

    @InjectMocks
    private LivroService livroService; // 👈 o nome aqui precisa ser exatamente o que você vai usar no teste

    @Mock
    private ILivroRepository livroRepository;

    @Mock
    private IEmprestimoRepository emprestimoRepository;

    @Mock
    private ILivroApi livroApi;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // Inicializa @Mock e @InjectMocks
    }

    // ================== TEST LISTAR ==================
    @Test
    void listar_deveRetornarPageDeLivroResponse() {
        Livro livro = new Livro();
        livro.setId(1L);

        Page<Livro> page = new PageImpl<>(List.of(livro));
        when(livroRepository.listar(any(Pageable.class))).thenReturn(page);

        Page<LivroResponse> result = livroService.listar(PageRequest.of(0, 10));

        assertEquals(1, result.getTotalElements());
        verify(livroRepository, times(1)).listar(any(Pageable.class));
    }

    // ================== TEST BUSCAR POR ID ==================
    @Test
    void buscarPorId_deveRetornarLivroResponse_quandoEncontrar() {
        Livro livro = new Livro();
        livro.setId(1L);

        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.of(livro));

        LivroResponse result = livroService.buscarPorId(1L);

        assertEquals(1L, result.id());
        verify(livroRepository, times(1)).buscarPorId(1L);
    }

    @Test
    void buscarPorId_deveLancarException_quandoNaoEncontrar() {
        when(livroRepository.buscarPorId(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> livroService.buscarPorId(1L));
    }

    // ================== TEST SALVAR ==================
    @Test
    void salvar_deveChamarRepositorioERetornarLivroResponse() {
        LivroSaveRequest request = mock(LivroSaveRequest.class);
        Livro livro = new Livro();
        livro.setId(1L);
        when(request.toLivro()).thenReturn(livro);
        when(livroRepository.salvar(livro)).thenReturn(livro);

        LivroResponse result = livroService.salvar(request);

        assertEquals(1L, result.id());
        verify(livroRepository, times(1)).salvar(livro);
    }

    // ================== TEST ATUALIZAR ==================
    @Test
    void atualizar_deveChamarRepositorioERetornarLivroResponse() {
        LivroSaveRequest request = mock(LivroSaveRequest.class);
        Livro livro = new Livro();
        livro.setId(1L);
        when(request.toLivro()).thenReturn(livro);

        when(livroRepository.salvar(livro)).thenReturn(livro);

        LivroResponse result = livroService.atualizar(1L, request);

        assertEquals(1L, result.id());
        verify(livroRepository, times(1)).salvar(livro);
    }

    // ================== TEST DELETAR ==================
    @Test
    void deletar_deveLancarException_quandoLivroAssociadoEmprestimo() {
        when(emprestimoRepository.existsByLivroId(1L)).thenReturn(true);

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> livroService.deletar(1L));

        assertEquals("Não é possível excluir o livro, pois ele está associado a um ou mais empréstimos.", exception.getMessage());
    }

    @Test
    void deletar_deveChamarRepositorio_quandoLivroNaoAssociado() {
        when(emprestimoRepository.existsByLivroId(1L)).thenReturn(false);

        livroService.deletar(1L);

        verify(livroRepository, times(1)).deletar(1L);
    }

    // ================== TEST BUSCAR LIVROS POR TITULO ==================
    @Test
    void buscarLivrosPorTitulo_deveRetornarLista() {
        // Mockando o response que viria da API externa
        LivroGoogleBooksResponse livroResponse = new LivroGoogleBooksResponse(
                "123",
                "Java Avançado",
                "Autor Exemplo",
                "2020-01-01",
                "9781234567890",
                "Tecnologia"
        );

        when(livroApi.buscarLivrosPorTitulo("Java")).thenReturn(List.of(livroResponse));

        List<LivroGoogleBooksResponse> result = livroService.buscarLivrosPorTitulo("Java");

        assertEquals(1, result.size());
        assertEquals("123", result.get(0).id());
        assertEquals("Java Avançado", result.get(0).titulo());
        verify(livroApi, times(1)).buscarLivrosPorTitulo("Java");
    }
}
