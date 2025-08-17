package com.desafio.domain.emprestimo.service;

import com.desafio.domain.emprestimo.controller.request.EmprestimoSaveRequest;
import com.desafio.domain.emprestimo.controller.response.EmprestimoResponse;
import com.desafio.domain.emprestimo.entity.Emprestimo;
import com.desafio.domain.emprestimo.enums.Status;
import com.desafio.infrastructure.repository.IEmprestimoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmprestimoService {

    @Autowired
    private final IEmprestimoRepository emprestimoRepository;

    public Page<EmprestimoResponse> listar(Pageable pageable) {
        Page<Emprestimo> emprestimo = emprestimoRepository.listar(pageable);
        return emprestimo.map(EmprestimoResponse::fromEntity);
    }

    public void devolverLivro(Long id) {
        Emprestimo emprestimo = emprestimoRepository.findById(id);
        emprestimo.setDataDevolucao(LocalDateTime.now());
        emprestimo.setStatus(Status.DEVOLVIDO);
        emprestimoRepository.devolverLivro(emprestimo);
    }

    public void salvar(EmprestimoSaveRequest emprestimoSaveRequest) throws IllegalStateException, IllegalArgumentException{
        List<Emprestimo> ativos = emprestimoRepository.findEmprestimosAtivosByLivro(emprestimoSaveRequest.getIdLivro().toString());

        if (!ativos.isEmpty()) {
            throw new IllegalStateException("Este livro já está emprestado no momento.");
        }

        if (emprestimoSaveRequest.getDataEmprestimo().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("A data do empréstimo não pode ser maior que a data atual.");
        }

        Emprestimo emprestimo = emprestimoSaveRequest.toEmprestimo();
        emprestimo.setStatus(Status.EMPRESTADO);

        emprestimoRepository.salvar(emprestimo);
    }
}
