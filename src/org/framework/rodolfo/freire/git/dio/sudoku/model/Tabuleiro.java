package org.framework.rodolfo.freire.git.dio.sudoku.model;

public class Tabuleiro {

    private final Celula[][] grade = new Celula[9][9];

    public Tabuleiro() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                grade[i][j] = new Celula(0, false);
            }
        }
    }

    public Celula getCelula(int linha, int coluna) {
        return grade[linha][coluna];
    }

    public Celula[][] getGrade() {
        return grade;
    }
}

