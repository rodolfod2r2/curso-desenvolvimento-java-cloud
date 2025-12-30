package org.framework.rodolfo.freire.git.dio.basicos;

public class FormatadorTelefone {

    public static String formatar(String entrada) {
        String numeros = entrada.replaceAll("\\D", "");

        switch (numeros.length()) {
            case 8:
                return "Telefone fixo: " +
                        numeros.substring(0,4) + "-" + numeros.substring(4);
            case 9:
                return "Celular: " +
                        numeros.substring(0,5) + "-" + numeros.substring(5);
            case 10:
                return "Telefone fixo com DDD: (" +
                        numeros.substring(0,2) + ")" +
                        numeros.substring(2,6) + "-" +
                        numeros.substring(6);
            case 11:
                return "Celular com DDD: (" +
                        numeros.substring(0,2) + ")" +
                        numeros.substring(2,7) + "-" +
                        numeros.substring(7);
            default:
                return "Entrada inválida";
        }
    }

    public static void main(String[] args) {
        System.out.println(formatar("(11)9a876-4321"));
        System.out.println(formatar("123"));
        System.out.println(formatar("98765432"));
    }
}

