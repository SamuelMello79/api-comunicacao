package com.luizalebs.comunicacao_api.api.dto;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;

import java.time.LocalDateTime;

public record ComunicacaoOutDTOFixture(
        Long id, LocalDateTime dataHoraEnvio, String nomeDestinatario, String emailDestinario,
        String telefoneDestinatario, String mensagem, StatusEnvioEnum statusEnvio
) {
    public static ComunicacaoOutDTO build(Long id, LocalDateTime dataHoraEnvio, String nomeDestinatario, String emailDestinario, String telefoneDestinatario, String mensagem, StatusEnvioEnum statusEnvio) {
        return new ComunicacaoOutDTO(id, dataHoraEnvio, nomeDestinatario, emailDestinario, telefoneDestinatario, mensagem, statusEnvio);
    }
}
