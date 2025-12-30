package org.framework.rodolfo.freire.git.dio.usuario.model;

public class Vendedor extends Usuario {

    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha, false);
    }

    public void realizarVenda() {
        quantidadeVendas++;
    }

    public int getQuantidadeVendas() {
        return quantidadeVendas;
    }

    public void consultarVendas() {
    }
}

