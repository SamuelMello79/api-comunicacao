package com.luizalebs.comunicacao_api.api.dto;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;

import java.time.LocalDateTime;
import java.util.Date;

public record ComunicacaoInDTOFixture(
        LocalDateTime dataHoraEnvio,
        String nomeDestinatario,
        String emailDestinatario,
        String telefoneDestinatario,
        String mensagem,
        StatusEnvioEnum statusEnvio
) {
    public static ComunicacaoInDTO build(LocalDateTime dataHoraEnvio, String nomeDestinatario,
                                         String emailDestinatario, String telefoneDestinatario,
                                         String mensagem, StatusEnvioEnum statusEnvio) {
        return new ComunicacaoInDTO(dataHoraEnvio, nomeDestinatario, emailDestinatario,
                telefoneDestinatario, mensagem, statusEnvio);
    }
}
