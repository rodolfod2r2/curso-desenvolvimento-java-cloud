package org.framework.rodolfo.freire.git.dio.memoria.service;

import org.framework.rodolfo.freire.git.dio.memoria.model.Carta;
import org.framework.rodolfo.freire.git.dio.memoria.model.Colecao;
import org.framework.rodolfo.freire.git.dio.memoria.model.Jogo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MemoriaService {

    public Jogo iniciarJogo(Colecao colecao) {
        List<Carta> cartas = new ArrayList<>();

        for (String s : colecao.getCartas()) {
            cartas.add(new Carta(s));
            cartas.add(new Carta(s));
        }

        Collections.shuffle(cartas);
        return new Jogo(colecao.getNome(), cartas);
    }

    public void virar(Jogo jogo, int p1, int p2) {
        Carta c1 = jogo.getTabuleiro().get(p1);
        Carta c2 = jogo.getTabuleiro().get(p2);

        if (c1.isRemovida() || c2.isRemovida()) return;

        jogo.registrarLance();

        if (c1.getConteudo().equals(c2.getConteudo())) {
            c1.remover();
            c2.remover();
            jogo.registrarAcerto();
        }
    }

    public boolean terminou(Jogo jogo) {
        return jogo.getTabuleiro().stream().allMatch(Carta::isRemovida);
    }

}
