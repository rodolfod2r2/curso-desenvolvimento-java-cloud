package org.framework.rodolfo.freire.git.dio.marketing.service;

public class WhatsAppService implements ServicoMensagem {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando WhatsApp: " + mensagem);
    }
}

