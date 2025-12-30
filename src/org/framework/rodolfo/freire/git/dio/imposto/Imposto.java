package org.framework.rodolfo.freire.git.dio.imposto;

import org.framework.rodolfo.freire.git.dio.imposto.model.*;

public class Imposto {

    public static void main(String[] args) {
        Produto[] produtos = {
                new Alimentacao(100),
                new SaudeBemEstar(200),
                new Vestuario(150),
                new Cultura(80)
        };

        for (Produto produto : produtos) {
            System.out.println("Imposto: R$ {} " + produto.calcularImposto());
        }
    }

}
