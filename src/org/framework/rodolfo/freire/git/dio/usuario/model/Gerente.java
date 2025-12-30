package org.framework.rodolfo.freire.git.dio.usuario.model;

public class Gerente extends Usuario {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public void gerarRelatorioFinanceiro() {
    }

    public void consultarVendas() {
    }
}

