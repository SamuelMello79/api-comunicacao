package com.luizalebs.comunicacao_api.infraestructure.client;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "notificacao", url = "${api.notificacao.url}")
public interface NotificacaoClient {
    @PostMapping("/comunicado")
    void sendEmail(@RequestBody ComunicacaoOutDTO comunicacaoDTO);
}
