package org.framework.rodolfo.freire.git.dio.imposto.model;

public class SaudeBemEstar extends Produto {
    public SaudeBemEstar(double valor) {
        super(valor);
    }

    @Override
    public double calcularImposto() {
        return valor * 0.015;
    }
}

