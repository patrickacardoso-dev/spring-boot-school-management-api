package com.patrick.demo;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public List<Aluno> listar() {
        return alunoRepository.findAll();
    }

public Aluno atualizar(int id, String nome, String email, int idade) {
    Aluno aluno = alunoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Aluno não encontrado"
        ));

    aluno.setNome(nome);
    aluno.setEmail(email);
    aluno.setIdade(idade);

    return alunoRepository.save(aluno);
}

    public Aluno cadastrar(String nome, String email, int idade) {
        Aluno aluno = new Aluno(nome, email, idade);
        return alunoRepository.save(aluno);
    }

    public void excluir(int id) {
    Aluno aluno = alunoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Aluno não encontrado"
        ));

    alunoRepository.delete(aluno);
}

}
