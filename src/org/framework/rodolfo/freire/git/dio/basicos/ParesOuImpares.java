package org.framework.rodolfo.freire.git.dio.basicos;

import java.util.Scanner;

public class ParesOuImpares {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int inicio = scanner.nextInt();

        System.out.print("Digite o segundo número (maior que o primeiro): ");
        int fim = scanner.nextInt();

        System.out.print("Digite 1 para PAR ou 2 para ÍMPAR: ");
        int opcao = scanner.nextInt();

        for (int i = fim; i >= inicio; i--) {
            if (opcao == 1 && i % 2 == 0) {
                System.out.println(i);
            }
            if (opcao == 2 && i % 2 != 0) {
                System.out.println(i);
            }
        }

        scanner.close();
    }
}

