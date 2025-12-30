package org.framework.rodolfo.freire.git.dio.sudoku.service;

import org.framework.rodolfo.freire.git.dio.sudoku.model.Celula;
import org.framework.rodolfo.freire.git.dio.sudoku.model.StatusJogo;
import org.framework.rodolfo.freire.git.dio.sudoku.model.Tabuleiro;

public class SudokuService {

    private final Tabuleiro tabuleiro;
    private boolean iniciado = false;

    public SudokuService(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
    }

    public void iniciarJogo(String[] args) {
        for (String arg : args) {
            // formato esperado: linha,coluna,valor
            String[] partes = arg.split(",");
            int l = Integer.parseInt(partes[0]);
            int c = Integer.parseInt(partes[1]);
            int v = Integer.parseInt(partes[2]);

            tabuleiro.getGrade()[l][c] = new Celula(v, true);
        }
        iniciado = true;
    }

    public boolean colocarNumero(int linha, int coluna, int valor) {
        Celula c = tabuleiro.getCelula(linha, coluna);
        if (!c.estaVazia()) return false;
        c.setValor(valor);
        return true;
    }

    public boolean removerNumero(int linha, int coluna) {
        Celula c = tabuleiro.getCelula(linha, coluna);
        if (c.isFixa()) return false;
        c.setValor(0);
        return true;
    }

    public void limparUsuario() {
        for (Celula[] linha : tabuleiro.getGrade()) {
            for (Celula c : linha) {
                if (!c.isFixa()) {
                    c.setValor(0);
                }
            }
        }
    }

    public boolean temErros() {
        for (int i = 0; i < 9; i++) {
            if (erroLinha(i) || erroColuna(i)) return true;
        }
        return erroBlocos();
    }

    private boolean erroLinha(int l) {
        boolean[] vistos = new boolean[10];
        for (int c = 0; c < 9; c++) {
            int v = tabuleiro.getCelula(l, c).getValor();
            if (v != 0 && vistos[v]) return true;
            vistos[v] = true;
        }
        return false;
    }

    private boolean erroColuna(int c) {
        boolean[] vistos = new boolean[10];
        for (int l = 0; l < 9; l++) {
            int v = tabuleiro.getCelula(l, c).getValor();
            if (v != 0 && vistos[v]) return true;
            vistos[v] = true;
        }
        return false;
    }

    private boolean erroBlocos() {
        for (int bl = 0; bl < 9; bl++) {
            boolean[] vistos = new boolean[10];
            int linhaBase = (bl / 3) * 3;
            int colBase = (bl % 3) * 3;

            for (int l = linhaBase; l < linhaBase + 3; l++) {
                for (int c = colBase; c < colBase + 3; c++) {
                    int v = tabuleiro.getCelula(l, c).getValor();
                    if (v != 0 && vistos[v]) return true;
                    vistos[v] = true;
                }
            }
        }
        return false;
    }

    public StatusJogo statusJogo() {
        if (!iniciado) return StatusJogo.NAO_INICIADO;

        for (Celula[] linha : tabuleiro.getGrade()) {
            for (Celula c : linha) {
                if (c.estaVazia()) return StatusJogo.INCOMPLETO;
            }
        }
        return StatusJogo.COMPLETO;
    }

    public void imprimirTabuleiro() {
        System.out.println("\n===== SUDOKU =====");
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) System.out.println("-------------------------");
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                int v = tabuleiro.getCelula(i, j).getValor();
                System.out.print((v == 0 ? "." : v) + " ");
            }
            System.out.println("|");
        }
        System.out.println("-------------------------");
    }
}
