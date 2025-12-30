package org.framework.rodolfo.freire.git.dio.calculadora.operacoes;

public class Potencia implements Operacao {
    @Override
    public double calcular(double a, double b) {
        return Math.pow(a, b);
    }
}

