package org.framework.rodolfo.freire.git.dio.basicos;

import java.util.Scanner;

public class CalculadoraSimples {

    public static double somar(String entrada) {
        String[] valores = entrada.split(",");
        double soma = 0;

        for (String v : valores) {
            soma += Double.parseDouble(v.trim());
        }
        return soma;
    }

    public static double subtrair(String entrada) {
        String[] valores = entrada.split(",");
        double resultado = Double.parseDouble(valores[0].trim());

        for (int i = 1; i < valores.length; i++) {
            resultado -= Double.parseDouble(valores[i].trim());
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe os números separados por vírgula:");
        String entrada = sc.nextLine();

        System.out.println("Soma: " + somar(entrada));
        System.out.println("Subtração: " + subtrair(entrada));
    }

}
