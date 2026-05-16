package com.mattos.projetoATM.entidades;

import java.util.List;

public class Cliente {

    //Atributos
    private String nome;
    private Long cpf;
    private String endereco;
    private List<Conta> contas;

    //Construtores
    public Cliente(String nome, Long cpf, String endereco) {

        //Validações
        if(nome == null) {
            throw new IllegalArgumentException("O nome não pode ser nulo!");
        }
        if(cpf == null) {
            throw new IllegalArgumentException("O CPF não pode ser nulo!");
        }
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

    //Getters
    public String getNome() {
        return nome;
    }
    public Long getCpf() {
        return cpf;
    }
    public String getEndereco() {
        return endereco;
    }
    public List<Conta> contas() {
        return contas;
    }

    //Setters
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void adicionarConta(Conta conta) {

    }
}
