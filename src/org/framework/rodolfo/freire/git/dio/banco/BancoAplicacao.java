package org.framework.rodolfo.freire.git.dio.banco;

import org.framework.rodolfo.freire.git.dio.banco.service.ContaBancariaService;

public class BancoAplicacao {

    public static void main(String[] args) {

        ContaBancariaService conta = new ContaBancariaService(600);

        System.out.println("Saldo: " + conta.consultarSaldo());
        System.out.println("Cheque especial: " + conta.consultarChequeEspecial());

        conta.sacar(700);

        System.out.println("Usando cheque especial: " + conta.estaUsandoChequeEspecial());
        System.out.println("Saldo após saque: " + conta.consultarSaldo());

        conta.depositar(300);

        System.out.println("Saldo após depósito: " + conta.consultarSaldo());

    }

}
