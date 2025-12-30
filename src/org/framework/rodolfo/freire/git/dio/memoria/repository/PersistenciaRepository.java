package org.framework.rodolfo.freire.git.dio.memoria.repository;

import org.framework.rodolfo.freire.git.dio.memoria.model.Carta;
import org.framework.rodolfo.freire.git.dio.memoria.model.Jogo;
import org.framework.rodolfo.freire.git.dio.memoria.model.StatusJogo;

import java.io.*;
import java.util.*;

public class PersistenciaRepository {

    private static final String ARQUIVO = "jogo_memoria.txt";

    public static void salvar(Jogo jogo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))) {

            bw.write(jogo.getStatus().name());
            bw.newLine();
            bw.write(jogo.getLances() + ";" + jogo.getAcertos());
            bw.newLine();

            for (Carta c : jogo.getTabuleiro()) {
                bw.write(c.getConteudo() + ";" + c.isRemovida());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar o jogo.");
        }
    }

    public static Jogo carregar() {
        File file = new File(ARQUIVO);
        if (!file.exists()) return null;

        try (Scanner sc = new Scanner(file)) {

            StatusJogo status = StatusJogo.valueOf(sc.nextLine());

            String[] stats = sc.nextLine().split(";");
            int lances = Integer.parseInt(stats[0]);
            int acertos = Integer.parseInt(stats[1]);

            List<Carta> cartas = new ArrayList<>();
            while (sc.hasNextLine()) {
                String[] dados = sc.nextLine().split(";");
                Carta c = new Carta(dados[0]);
                if (Boolean.parseBoolean(dados[1])) c.remover();
                cartas.add(c);
            }

            Jogo jogo = new Jogo("Coleção carregada", cartas);
            for (int i = 0; i < lances; i++) jogo.registrarLance();
            for (int i = 0; i < acertos; i++) jogo.registrarAcerto();
            jogo.setStatus(status);

            return jogo;

        } catch (Exception e) {
            System.out.println("Erro ao carregar o jogo.");
            return null;
        }
    }
}

