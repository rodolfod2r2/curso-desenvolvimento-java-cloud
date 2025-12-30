package org.framework.rodolfo.freire.git.dio.memoria.model;

import java.util.List;

public class Colecao {
    private String nome;
    private List<String> cartas;

    public Colecao(String nome, List<String> cartas) {
        this.nome = nome;
        this.cartas = cartas;
    }

    public String getNome() {
        return nome;
    }

    public List<String> getCartas() {
        return cartas;
    }
}

