package org.framework.rodolfo.freire.git.dio.basicos;

import java.util.Scanner;

public class AreaQuadrado {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho do lado do quadrado: ");
        double lado = scanner.nextDouble();

        double area = lado * lado;

        System.out.println("Área do quadrado: " + area);

        scanner.close();
    }
}

