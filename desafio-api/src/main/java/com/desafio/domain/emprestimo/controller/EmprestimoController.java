package com.desafio.domain.emprestimo.controller;

import com.desafio.domain.emprestimo.controller.request.EmprestimoSaveRequest;
import com.desafio.domain.emprestimo.controller.response.EmprestimoResponse;
import com.desafio.domain.emprestimo.service.EmprestimoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/emprestimos")
@RequiredArgsConstructor
public class EmprestimoController {

    @Autowired
    private final EmprestimoService emprestimoService;

    @GetMapping
    public Page<EmprestimoResponse> listar(Pageable pageable) {
        return emprestimoService.listar(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criar(@Valid @RequestBody EmprestimoSaveRequest emprestimoSaveRequest) throws IllegalStateException, IllegalArgumentException{
        emprestimoService.salvar(emprestimoSaveRequest);
    }

    @PutMapping("/devolver/{id}")
    public void devolver(@PathVariable Long id) {
        emprestimoService.devolverLivro(id);
    }
}
