package org.framework.rodolfo.freire.git.dio.relogio;

import org.framework.rodolfo.freire.git.dio.relogio.model.Relogio;
import org.framework.rodolfo.freire.git.dio.relogio.model.RelogioAmericano;
import org.framework.rodolfo.freire.git.dio.relogio.model.RelogioBrasileiro;

public class Horas {

    public static void main(String[] args) {

        System.out.println("\n=== RELÓGIOS ===");

        Relogio relogioBR = new RelogioBrasileiro();
        relogioBR.setHora(18);
        relogioBR.setMinuto(30);
        relogioBR.setSegundo(45);

        System.out.println("Horário brasileiro: " + relogioBR.getHorario());

        Relogio relogioUS = new RelogioAmericano();
        relogioUS.ajustar(relogioBR);

        System.out.println("Horário americano: " + relogioUS.getHorario());
    }

}
