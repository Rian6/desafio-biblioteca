package com.desafio.domain.emprestimo.service;

import com.desafio.domain.emprestimo.controller.request.EmprestimoSaveRequest;
import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.emprestimo.enums.Status;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmprestimoServiceTest {

    @Mock
    private IEmprestimoRepository emprestimoRepository;

    @InjectMocks
    private EmprestimoService emprestimoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // ================== TEST LISTAR ==================
    @Test
    void listar_deveRetornarPageDeEmprestimos() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(1L);

        Page<Emprestimo> page = new PageImpl<>(List.of(emprestimo));
        when(emprestimoRepository.listar(any(Pageable.class))).thenReturn(page);

        Page<?> result = emprestimoService.listar(PageRequest.of(0, 10));

        assertEquals(1, result.getTotalElements());
        verify(emprestimoRepository, times(1)).listar(any(Pageable.class));
    }

    // ================== TEST DEVOLVER LIVRO ==================
    @Test
    void devolverLivro_deveAtualizarStatusEDataDevolucao() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(1L);
        emprestimo.setStatus(Status.EMPRESTADO);

        when(emprestimoRepository.findById(1L)).thenReturn(emprestimo);

        emprestimoService.devolverLivro(1L);

        assertEquals(Status.DEVOLVIDO, emprestimo.getStatus());
        assertNotNull(emprestimo.getDataDevolucao());
        verify(emprestimoRepository, times(1)).devolverLivro(emprestimo);
    }

    // ================== TEST SALVAR ==================
    @Test
    void salvar_deveLancarException_seLivroJaEmprestado() {
        EmprestimoSaveRequest request = mock(EmprestimoSaveRequest.class);
        when(request.getIdLivro()).thenReturn(1L);

        when(emprestimoRepository.findEmprestimosAtivosByLivro("1"))
                .thenReturn(List.of(new Emprestimo()));

        IllegalStateException exception = assertThrows(IllegalStateException.class,
                () -> emprestimoService.salvar(request));

        assertEquals("Este livro já está emprestado no momento.", exception.getMessage());
    }

    @Test
    void salvar_deveLancarException_seDataMaiorQueHoje() {
        EmprestimoSaveRequest request = mock(EmprestimoSaveRequest.class);
        when(request.getIdLivro()).thenReturn(1L);
        when(request.getDataEmprestimo()).thenReturn(LocalDateTime.now().plusDays(1));
        when(emprestimoRepository.findEmprestimosAtivosByLivro("1"))
                .thenReturn(Collections.emptyList());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> emprestimoService.salvar(request));

        assertEquals("A data do empréstimo não pode ser maior que a data atual.", exception.getMessage());
    }

    @Test
    void salvar_deveChamarRepositorio_seTudoValido() {
        EmprestimoSaveRequest request = mock(EmprestimoSaveRequest.class);
        when(request.getIdLivro()).thenReturn(1L);
        when(request.getDataEmprestimo()).thenReturn(LocalDateTime.now().minusDays(1));

        when(emprestimoRepository.findEmprestimosAtivosByLivro("1"))
                .thenReturn(Collections.emptyList());

        Emprestimo emprestimoMock = new Emprestimo();
        when(request.toEmprestimo()).thenReturn(emprestimoMock);

        emprestimoService.salvar(request);

        assertEquals(Status.EMPRESTADO, emprestimoMock.getStatus());
        verify(emprestimoRepository, times(1)).salvar(emprestimoMock);
    }
}
