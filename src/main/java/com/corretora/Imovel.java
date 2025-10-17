package com.corretora;

public abstract class Imovel {

    protected String endereco;
    protected int numero;
    private double valorAluguelMensal;
    protected boolean alugado;
    private Proprietario proprietario;
    private Inquilino inquilino;

    public Imovel(String endereco, int numero, double valorAluguelMensal, Proprietario proprietario) {
        this.endereco = endereco;
        this.numero = numero;
        this.valorAluguelMensal = valorAluguelMensal;
        this.proprietario = proprietario;
        this.alugado = false;
        this.inquilino = null;
    }

    public abstract String estaAlugado();

    public double calcularAluguel(int meses) {
        return this.valorAluguelMensal * meses;
    }

    public String contatoProprietario() {
        return "Nome: " + proprietario.getNome() + ", Telefone: " + proprietario.getTelefone();
    }

    public String getEndereco() {
        return endereco;
    }

    public int getNumero() {
        return numero;
    }

    public double getValorAluguelMensal() {
        return valorAluguelMensal;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public boolean isAlugado() {
        return this.alugado;
    }

    public void setAlugado(boolean alugado) {
        this.alugado = alugado;
    }

    public Inquilino getInquilino() {
        return inquilino;
    }

    public void setInquilino(Inquilino inquilino) {
        this.inquilino = inquilino;
    }
}