package org.framework.rodolfo.freire.git.dio.basicos;

import java.time.Year;
import java.util.Scanner;

public class IdadePessoa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        int idade = Year.now().getValue() - anoNascimento;

        System.out.println("Olá " + nome + " você tem " + idade + " anos");

        scanner.close();
    }
}

