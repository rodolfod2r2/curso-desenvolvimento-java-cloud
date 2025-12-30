package org.framework.rodolfo.freire.git.dio.calculadora;

import org.framework.rodolfo.freire.git.dio.calculadora.operacoes.*;

import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        while (executando) {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("5 - Potência");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();

            if (opcao == 6) {
                executando = false;
                System.out.println("Encerrando calculadora...");
                continue;
            }

            System.out.print("Informe o primeiro número: ");
            double a = scanner.nextDouble();

            System.out.print("Informe o segundo número: ");
            double b = scanner.nextDouble();

            try {
                switch (opcao) {
                    case 1 -> {
                        Operacao soma = new Soma();
                        System.out.println("Resultado: " + soma.calcular(a, b));
                    }
                    case 2 -> {
                        Operacao sub = new Subtracao();
                        System.out.println("Resultado: " + sub.calcular(a, b));
                    }
                    case 3 -> {
                        Operacao mult = new Multiplicacao();
                        System.out.println("Resultado: " + mult.calcular(a, b));
                    }
                    case 4 -> {
                        Operacao div = new Divisao();
                        double resultado = div.calcular(a, b);
                        double resto = a % b;
                        System.out.println("Resultado: " + resultado);
                        System.out.println("Resto: " + resto);
                    }
                    case 5 -> {
                        Potencia pot = new Potencia();
                        System.out.println("Resultado: " + pot.calcular(a, b));
                    }
                    default -> System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        scanner.close();
    }

}
