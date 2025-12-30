package org.framework.rodolfo.freire.git.dio.relogio.model;

public class RelogioBrasileiro extends Relogio {

    @Override
    public void setHora(int hora) {
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
        }
    }

    @Override
    public void ajustar(Relogio relogio) {
        this.hora = relogio.hora;
        this.minuto = relogio.minuto;
        this.segundo = relogio.segundo;
    }
}

