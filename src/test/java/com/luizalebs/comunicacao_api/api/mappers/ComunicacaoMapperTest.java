package com.luizalebs.comunicacao_api.api.mappers;

import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTOFixture;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTOFixture;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoMapper;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ComunicacaoMapperTest {

    private ComunicacaoMapper comunicacaoMapper;
    private ComunicacaoEntity comunicacaoEntity;
    private ComunicacaoOutDTO comunicacaoOutDTO;
    private ComunicacaoInDTO comunicacaoInDTO;

    @BeforeEach
    public void setup() {
        comunicacaoMapper = Mappers.getMapper(ComunicacaoMapper.class);

        comunicacaoEntity = ComunicacaoEntity.builder()
                .id(1L)
                .nomeDestinatario("Samuel")
                .emailDestinatario("samuel@gmail.com")
                .telefoneDestinatario("15996669999")
                .dataHoraEnvio(LocalDateTime.parse("2026-06-20T20:02:00"))
                .mensagem("Olá Samuel! Tudo bem?")
                .statusEnvio(StatusEnvioEnum.PENDENTE)
                .build();

        comunicacaoOutDTO = ComunicacaoOutDTOFixture.build(1L, LocalDateTime.parse("2026-06-20T20:02:00"), "Samuel", "samuel@gmail.com", "15996669999", "Olá Samuel! Tudo bem?", StatusEnvioEnum.PENDENTE);

        comunicacaoInDTO = ComunicacaoInDTOFixture.build(LocalDateTime.parse("2026-06-20T20:02:00"), "Samuel", "samuel@gmail.com", "15996669999", "Olá Samuel! Tudo bem?", StatusEnvioEnum.PENDENTE);
    }

    @Test
    @DisplayName("Deve converter Entity para OutDTO com sucesso")
    void deveConverterParaComunicacaoOutDTO() {
        ComunicacaoOutDTO dto = comunicacaoMapper.toDto(comunicacaoEntity);

        assertAll(
                "Deve converter todos os campos corretamente",
                () -> assertEquals(comunicacaoOutDTO.getId(), dto.getId()),
                () -> assertEquals(comunicacaoOutDTO.getNomeDestinatario(), dto.getNomeDestinatario()),
                () -> assertEquals(comunicacaoOutDTO.getEmailDestinatario(), dto.getEmailDestinatario()),
                () -> assertEquals(comunicacaoOutDTO.getTelefoneDestinatario(), dto.getTelefoneDestinatario()),
                () -> assertEquals(comunicacaoOutDTO.getDataHoraEnvio(), dto.getDataHoraEnvio()),
                () -> assertEquals(comunicacaoOutDTO.getMensagem(), dto.getMensagem()),
                () -> assertEquals(comunicacaoOutDTO.getStatusEnvio(), dto.getStatusEnvio())
        );
    }

    @Test
    @DisplayName("Deve converter InDTO para Entity com sucesso")
    void deveConverterParaComunicacaoEntity() {
        ComunicacaoEntity entity = comunicacaoMapper.toEntity(comunicacaoInDTO);

        assertAll(
            "Deve converter todos os campos corretamente",
                () -> assertEquals(comunicacaoEntity.getNomeDestinatario(), entity.getNomeDestinatario()),
                () -> assertEquals(comunicacaoEntity.getEmailDestinatario(), entity.getEmailDestinatario()),
                () -> assertEquals(comunicacaoEntity.getTelefoneDestinatario(), entity.getTelefoneDestinatario()),
                () -> assertEquals(comunicacaoEntity.getDataHoraEnvio(), entity.getDataHoraEnvio()),
                () -> assertEquals(comunicacaoEntity.getMensagem(), entity.getMensagem()),
                () -> assertEquals(comunicacaoEntity.getStatusEnvio(),entity.getStatusEnvio()),
                () -> assertNull(entity.getId(), "ID deve ser nulo na conversão de DTO")
        );
    }
}
