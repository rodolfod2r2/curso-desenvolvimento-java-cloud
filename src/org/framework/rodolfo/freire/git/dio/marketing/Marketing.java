package org.framework.rodolfo.freire.git.dio.marketing;

import org.framework.rodolfo.freire.git.dio.marketing.service.*;

public class Marketing {

    public static void main(String[] args) {
        ServicoMensagem[] servicos = {
                new SmsService(),
                new EmailService(),
                new RedesSociaisService(),
                new WhatsAppService()
        };

        for (ServicoMensagem servico : servicos) {
            servico.enviarMensagem("Promoção imperdível!");
        }
    }

}
