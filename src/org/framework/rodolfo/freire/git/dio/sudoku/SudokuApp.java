package org.framework.rodolfo.freire.git.dio.sudoku;

import org.framework.rodolfo.freire.git.dio.sudoku.model.StatusJogo;
import org.framework.rodolfo.freire.git.dio.sudoku.model.Tabuleiro;
import org.framework.rodolfo.freire.git.dio.sudoku.service.SudokuService;

import java.util.Scanner;

public class SudokuApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Tabuleiro tabuleiro = new Tabuleiro();
        SudokuService service = new SudokuService(tabuleiro);

        boolean rodando = true;

        while (rodando) {
            System.out.println("""
                \nMENU SUDOKU
                1 - Iniciar novo jogo
                2 - Colocar número
                3 - Remover número
                4 - Ver jogo
                5 - Ver status do jogo
                6 - Limpar números do usuário
                7 - Finalizar jogo
                """);

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> service.iniciarJogo(args);
                case 2 -> {
                    System.out.print("Linha Coluna Valor: ");
                    service.colocarNumero(sc.nextInt(), sc.nextInt(), sc.nextInt());
                }
                case 3 -> {
                    System.out.print("Linha Coluna: ");
                    if (!service.removerNumero(sc.nextInt(), sc.nextInt()))
                        System.out.println("Número fixo não pode ser removido.");
                }
                case 4 -> service.imprimirTabuleiro();
                case 5 -> {
                    System.out.println("Status: " + service.statusJogo());
                    System.out.println("Contém erros: " + service.temErros());
                }
                case 6 -> service.limparUsuario();
                case 7 -> {
                    if (service.statusJogo() == StatusJogo.COMPLETO && !service.temErros()) {
                        System.out.println("Parabéns! Jogo concluído.");
                        rodando = false;
                    } else {
                        System.out.println("Jogo incompleto ou contém erros.");
                    }
                }
            }
        }
        sc.close();
    }
}

