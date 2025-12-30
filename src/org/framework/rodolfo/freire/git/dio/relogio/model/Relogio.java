package org.framework.rodolfo.freire.git.dio.relogio.model;

public abstract class Relogio {

    protected int hora;
    protected int minuto;
    protected int segundo;

    public void setHora(int hora) {
        this.hora = hora;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    public void setSegundo(int segundo) {
        this.segundo = segundo;
    }

    public String getHorario() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }

    public abstract void ajustar(Relogio relogio);
}

