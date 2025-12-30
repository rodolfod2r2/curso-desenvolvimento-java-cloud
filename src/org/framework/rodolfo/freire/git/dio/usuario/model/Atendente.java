package org.framework.rodolfo.freire.git.dio.usuario.model;

public class Atendente extends Usuario {

    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public void receberPagamento(double valor) {
        valorEmCaixa += valor;
    }

    public double fecharCaixa() {
        double total = valorEmCaixa;
        valorEmCaixa = 0;
        return total;
    }
}

