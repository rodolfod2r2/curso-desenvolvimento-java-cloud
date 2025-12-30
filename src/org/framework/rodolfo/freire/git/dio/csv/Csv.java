package org.framework.rodolfo.freire.git.dio.csv;

import org.framework.rodolfo.freire.git.dio.csv.model.Campo;
import org.framework.rodolfo.freire.git.dio.csv.util.Conversor;
import org.framework.rodolfo.freire.git.dio.csv.util.GeradorEstruturas;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Csv {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Campo> campos = new ArrayList<>();

        while (true) {
            System.out.println("Informe no formato NOME;VALOR;TIPO; ou ENTER para finalizar:");
            String linha = sc.nextLine();

            if (linha.isEmpty()) break;

            String[] partes = linha.split(";");
            Object valorConvertido = Conversor.converter(partes[1], partes[2]);

            campos.add(new Campo(partes[0], valorConvertido));
        }

        System.out.println("\nJSON:");
        System.out.println(GeradorEstruturas.gerarJson(campos));

        System.out.println("\nXML:");
        System.out.println(GeradorEstruturas.gerarXml(campos));

        System.out.println("\nYAML:");
        System.out.println(GeradorEstruturas.gerarYaml(campos));
    }

}
