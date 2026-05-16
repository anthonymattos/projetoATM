package com.mattos.projetoATM.entidades;

import java.util.List;

public class Conta {

    private String numero;
    protected double saldo;
    private Cliente proprietario;
    private List<String> historicoTransacoes;

    public Conta(String numero, Cliente proprietario) {
        if(numero == null || numero.isEmpty() || numero.isBlank()) {
            throw new IllegalArgumentException("O numero não pode ser nulo!");
        }
        if(proprietario == null) {
            throw new IllegalArgumentException("O proprietário não pode ser nulo!");
        }

        this.numero = numero;
        this.proprietario = proprietario;
    }

    public String getNumero() {
        return numero;
    }
    public double getSaldo() {
        return saldo;
    }
    public Cliente getProprietario() {
        return proprietario;
    }
    public List<String> getHistoricoTransacoes() {
        return historicoTransacoes;
    }

    protected void adicionarTransacoes(String descricao) {

    }
}

