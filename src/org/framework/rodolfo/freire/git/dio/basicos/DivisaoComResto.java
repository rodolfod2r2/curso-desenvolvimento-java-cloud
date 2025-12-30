package org.framework.rodolfo.freire.git.dio.basicos;

import java.util.Scanner;

public class DivisaoComResto {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número inicial: ");
        int numeroBase = scanner.nextInt();

        while (true) {
            System.out.print("Digite outro número: ");
            int numero = scanner.nextInt();

            if (numero < numeroBase) {
                continue;
            }

            if (numero % numeroBase != 0) {
                System.out.println("Número dividido pelo inicial possui resto diferente de zero. Encerrando.");
                break;
            }

            System.out.println("Número válido: " + numero);
        }

        scanner.close();
    }
}

