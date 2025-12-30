package org.framework.rodolfo.freire.git.dio.imposto.model;

public class Cultura extends Produto {
    public Cultura(double valor) {
        super(valor);
    }

    @Override
    public double calcularImposto() {
        return valor * 0.04;
    }
}

