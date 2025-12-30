package org.framework.rodolfo.freire.git.dio.memoria.model;

import java.util.List;

public class Jogo {
    private String colecao;
    private List<Carta> tabuleiro;
    private int lances;
    private int acertos;
    private StatusJogo status;

    public Jogo(String colecao, List<Carta> tabuleiro) {
        this.colecao = colecao;
        this.tabuleiro = tabuleiro;
        this.status = StatusJogo.EM_ANDAMENTO;
    }

    public List<Carta> getTabuleiro() {
        return tabuleiro;
    }

    public void registrarLance() {
        lances++;
    }

    public void registrarAcerto() {
        acertos++;
    }

    public int getLances() {
        return lances;
    }

    public int getAcertos() {
        return acertos;
    }

    public StatusJogo getStatus() {
        return status;
    }

    public void setStatus(StatusJogo status) {
        this.status = status;
    }
}

