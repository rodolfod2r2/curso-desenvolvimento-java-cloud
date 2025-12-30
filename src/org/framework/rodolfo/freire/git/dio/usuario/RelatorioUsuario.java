package org.framework.rodolfo.freire.git.dio.usuario;

import org.framework.rodolfo.freire.git.dio.usuario.model.Atendente;
import org.framework.rodolfo.freire.git.dio.usuario.model.Gerente;
import org.framework.rodolfo.freire.git.dio.usuario.model.Vendedor;

public class RelatorioUsuario {

    public static void main(String[] args) {

        System.out.println("\n=== USUÁRIOS ===");

        Gerente gerente = new Gerente("Carlos", "carlos@email.com", "123");
        Vendedor vendedor = new Vendedor("Ana", "ana@email.com", "456");
        Atendente atendente = new Atendente("João", "joao@email.com", "789");

        gerente.realizarLogin("123");
        vendedor.realizarLogin("456");
        atendente.realizarLogin("789");

        vendedor.realizarVenda();
        vendedor.realizarVenda();

        atendente.receberPagamento(150);
        atendente.receberPagamento(200);

        System.out.println("RelatorioUsuario do vendedor: " + vendedor.getQuantidadeVendas());
        System.out.println("Valor em caixa: R$ " + atendente.fecharCaixa());
        System.out.println("Gerente é administrador? " + gerente.isAdministrador());

    }

}
