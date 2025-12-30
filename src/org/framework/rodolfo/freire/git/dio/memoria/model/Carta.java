package org.framework.rodolfo.freire.git.dio.memoria.model;

public class Carta {
    private String conteudo;
    private boolean removida;

    public Carta(String conteudo) {
        this.conteudo = conteudo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public boolean isRemovida() {
        return removida;
    }

    public void remover() {
        this.removida = true;
    }
}


