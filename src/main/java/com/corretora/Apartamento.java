package com.corretora;

public class Apartamento extends Imovel {

    public Apartamento(String endereco, int numero, double valorAluguelMensal, Proprietario proprietario) {
        super(endereco, numero, valorAluguelMensal, proprietario);
    }

    @Override
    public String estaAlugado() {
        if (this.alugado) {
            return "O apartamento de número " + this.numero + " está alugado.";
        } else {
            return "O apartamento de número " + this.numero + " está disponível.";
        }
    }
}