package com.desafio.domain.usuario.controller.request;

import com.desafio.domain.usuario.entity.Usuario;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UsuarioSaveRequest {
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    private String nome;

    @NotBlank(message = "Email é obrigatório")
    private String email;

    @NotBlank(message = "Data de cadastro é obrigatório")
    private LocalDateTime dataCadastro;

    @NotBlank(message = "Telefone é obrigatório")
    private String telefone;

    public Usuario toUsuario(){
        Usuario usuario = new Usuario();
        usuario.setId(id);
        usuario.setNome(nome);
        usuario.setEmail(email);
        usuario.setDataCadastro(dataCadastro);
        usuario.setTelefone(telefone);
        return usuario;
    }
}
