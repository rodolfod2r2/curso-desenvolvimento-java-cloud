package org.framework.rodolfo.freire.git.dio.relogio.model;

public class RelogioAmericano extends Relogio {

    @Override
    public void setHora(int hora) {
        if (hora >= 1 && hora <= 12) {
            this.hora = hora;
        }
    }

    @Override
    public void ajustar(Relogio relogio) {
        this.hora = relogio.hora > 12 ? relogio.hora - 12 : relogio.hora;
        this.minuto = relogio.minuto;
        this.segundo = relogio.segundo;
    }
}

