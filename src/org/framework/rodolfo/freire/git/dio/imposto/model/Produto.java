package org.framework.rodolfo.freire.git.dio.imposto.model;

public abstract class Produto {
    protected double valor;

    public Produto(double valor) {
        this.valor = valor;
    }

    public abstract double calcularImposto();
}

