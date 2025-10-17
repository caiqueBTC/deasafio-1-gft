package com.corretora;

public class Casa extends Imovel {

    public Casa(String endereco, int numero, double valorAluguelMensal, Proprietario proprietario) {
        super(endereco, numero, valorAluguelMensal, proprietario);
    }

    @Override
    public String estaAlugado() {
        if (this.alugado) {
            return "A casa está alugada.";
        } else {
            return "A casa está disponível.";
        }
    }
}