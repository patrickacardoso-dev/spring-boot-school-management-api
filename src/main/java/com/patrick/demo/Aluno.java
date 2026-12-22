package com.patrick.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;



@Entity
@Table(name = "alunos")
public class Aluno {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

private String nome;
private String email;
private int idade;

    public Aluno(){


    }

    public Aluno(int id, String nome, String email, int idade) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }


    public Aluno(String nome, String email, int idade) {
    this.nome = nome;
    this.email = email;
    this.idade = idade;
}


    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public int getIdade() {
        return idade;
    }


public void setNome (String nome){

    this.nome = nome ;
}

public void setEmail( String email){

    this.email = email;
}

public void setIdade (int idade){

    this.idade = idade;
}

}