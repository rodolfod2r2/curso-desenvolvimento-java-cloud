package org.framework.rodolfo.freire.git.dio.marketing.service;

public class RedesSociaisService implements ServicoMensagem {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Postando nas Redes Sociais: " + mensagem);
    }
}

