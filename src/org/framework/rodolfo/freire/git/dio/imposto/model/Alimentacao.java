package org.framework.rodolfo.freire.git.dio.imposto.model;

public class Alimentacao extends Produto {
    public Alimentacao(double valor) {
        super(valor);
    }

    @Override
    public double calcularImposto() {
        return valor * 0.01;
    }
}

