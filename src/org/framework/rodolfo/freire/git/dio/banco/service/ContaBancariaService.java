package org.framework.rodolfo.freire.git.dio.banco.service;

import org.framework.rodolfo.freire.git.dio.banco.model.ContaBancaria;

public class ContaBancariaService {

    private final ContaBancaria conta;

    public ContaBancariaService(double depositoInicial) {
        this.conta = new ContaBancaria(depositoInicial);
    }

    public double consultarSaldo() {
        return conta.getSaldo();
    }

    public double consultarChequeEspecial() {
        return conta.getChequeEspecialDisponivel();
    }

    public boolean estaUsandoChequeEspecial() {
        return conta.estaUsandoChequeEspecial();
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito.");
            return;
        }
        conta.depositar(valor);
    }

    public void sacar(double valor) {
        if (!conta.sacar(valor)) {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void pagarBoleto(double valor) {
        sacar(valor);
    }
}

