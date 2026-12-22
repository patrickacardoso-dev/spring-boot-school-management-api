package com.patrick.demo;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping("/alunos")
    public List<Aluno> listar() {
        return alunoService.listar();
    }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno cadastrar(@Valid @RequestBody AlunoCadastro dados) {
        return alunoService.cadastrar(dados.nome(), dados.email(), dados.idade());
    }

    @PutMapping("/alunos/{id}")
    public Aluno atualizar(
        @PathVariable("id") int id,
        @Valid @RequestBody AlunoCadastro dados
    ) {
        return alunoService.atualizar(id, dados.nome(), dados.email(), dados.idade());
    }

    @DeleteMapping("/alunos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("id") int id) {
        alunoService.excluir(id);
    }

    public record AlunoCadastro(
        @NotBlank String nome,
        @NotBlank @Email String email,
        @NotNull @PositiveOrZero Integer idade
    ) {
    }
}