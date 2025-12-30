package org.framework.rodolfo.freire.git.dio.banco.model;

public class ContaBancaria {

    private double saldo;
    private final double limiteChequeEspecial;
    private double chequeEspecialUsado;
    private boolean taxaPendente;

    public ContaBancaria(double depositoInicial) {
        this.saldo = depositoInicial;

        if (depositoInicial <= 500) {
            this.limiteChequeEspecial = 50;
        } else {
            this.limiteChequeEspecial = depositoInicial * 0.5;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public double getChequeEspecialDisponivel() {
        return limiteChequeEspecial - chequeEspecialUsado;
    }

    public boolean estaUsandoChequeEspecial() {
        return chequeEspecialUsado > 0;
    }

    public void depositar(double valor) {
        saldo += valor;
        cobrarTaxaSeNecessario();
    }

    public boolean sacar(double valor) {
        double saldoDisponivel = saldo + getChequeEspecialDisponivel();

        if (valor > saldoDisponivel) {
            return false;
        }

        if (valor <= saldo) {
            saldo -= valor;
        } else {
            double restante = valor - saldo;
            saldo = 0;
            chequeEspecialUsado += restante;
            taxaPendente = true;
        }
        return true;
    }

    private void cobrarTaxaSeNecessario() {
        if (taxaPendente && saldo > 0) {
            double taxa = chequeEspecialUsado * 0.2;
            if (saldo >= taxa) {
                saldo -= taxa;
                taxaPendente = false;
            }
        }
    }
}

