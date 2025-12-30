package org.framework.rodolfo.freire.git.dio.memoria;

import org.framework.rodolfo.freire.git.dio.memoria.model.Colecao;
import org.framework.rodolfo.freire.git.dio.memoria.model.Jogo;
import org.framework.rodolfo.freire.git.dio.memoria.model.StatusJogo;
import org.framework.rodolfo.freire.git.dio.memoria.repository.PersistenciaRepository;
import org.framework.rodolfo.freire.git.dio.memoria.service.MemoriaService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Memoria {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MemoriaService service = new MemoriaService();
        Jogo jogo = PersistenciaRepository.carregar();

        while (true) {
            System.out.println("""
                1 - Criar coleção e iniciar jogo
                2 - Continuar jogo
                3 - Sair
                """);

            int op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                List<String> cartas = new ArrayList<>();
                while (cartas.size() < 10) {
                    System.out.print("Informe o card: ");
                    cartas.add(sc.nextLine());
                }
                jogo = service.iniciarJogo(new Colecao("Coleção", cartas));
                jogar(sc, service, jogo);
            }

            if (op == 2 && jogo != null) {
                jogar(sc, service, jogo);
            }

            if (op == 3) break;
        }
    }

    private static void jogar(Scanner sc, MemoriaService service, Jogo jogo) {
        while (true) {
            System.out.println("1 - Virar cartas | 2 - Pausar");
            int op = sc.nextInt();

            if (op == 1) {
                System.out.print("Posições: ");
                service.virar(jogo, sc.nextInt(), sc.nextInt());

                if (service.terminou(jogo)) {
                    double aproveitamento =
                            (double) jogo.getAcertos() / jogo.getLances() * 100;

                    System.out.println("Finalizado!");
                    System.out.println("Lances: " + jogo.getLances());
                    System.out.println("Aproveitamento: " + aproveitamento + "%");
                    jogo.setStatus(StatusJogo.FINALIZADO);
                    PersistenciaRepository.salvar(jogo);
                    break;
                }
            } else {
                jogo.setStatus(StatusJogo.PAUSADO);
                PersistenciaRepository.salvar(jogo);
                break;
            }
        }
    }

}
