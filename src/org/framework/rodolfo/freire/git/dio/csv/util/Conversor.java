package org.framework.rodolfo.freire.git.dio.csv.util;

public class Conversor {

    public static Object converter(String valor, String tipo) {
        switch (tipo.toLowerCase()) {
            case "texto":
                return valor;
            case "inteiro":
                return Integer.parseInt(valor);
            case "decimal":
                return Double.parseDouble(valor);
            case "booleano":
                return Boolean.parseBoolean(valor);
            default:
                return valor;
        }
    }
}
