package org.framework.rodolfo.freire.git.dio.imposto.model;

public class Vestuario extends Produto {
    public Vestuario(double valor) {
        super(valor);
    }

    @Override
    public double calcularImposto() {
        return valor * 0.025;
    }
}

