package org.framework.rodolfo.freire.git.dio.cinema;

import org.framework.rodolfo.freire.git.dio.cinema.model.Ingresso;
import org.framework.rodolfo.freire.git.dio.cinema.model.IngressoFamilia;
import org.framework.rodolfo.freire.git.dio.cinema.model.MeiaEntrada;

public class Cinema {

    public static void main(String[] args) {

        System.out.println("=== INGRESSOS ===");

        Ingresso meia = new MeiaEntrada(40.0, "Interestelar", true);
        Ingresso familia = new IngressoFamilia(40.0, "Interestelar", false, 4);

        System.out.println("Meia entrada: R$ " + meia.getValorReal());
        System.out.println("Ingresso família: R$ " + familia.getValorReal());

    }

}
