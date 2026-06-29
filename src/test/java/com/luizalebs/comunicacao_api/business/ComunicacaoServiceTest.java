package com.luizalebs.comunicacao_api.business;

import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTOFixture;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTOFixture;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.mapper.ComunicacaoMapper;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.infraestructure.entities.ComunicacaoEntity;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.BadRequestException;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.ConflictException;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.NotFoundException;
import com.luizalebs.comunicacao_api.infraestructure.repositories.ComunicacaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ComunicacaoServiceTest {

    @InjectMocks
    private ComunicacaoService comunicacaoService;

    @Mock
    private ComunicacaoRepository repository;

    @Mock
    private ComunicacaoMapper converter;

    private ComunicacaoEntity comunicacaoEntity;
    private ComunicacaoEntity comunicacaoSavedEntity;
    private ComunicacaoEntity comunicacaoUpdatedEntity;
    private ComunicacaoEntity comunicacaoCanceledEntity;
    private List<ComunicacaoEntity> comunicacaoListEntity;
    private ComunicacaoInDTO comunicacaoInDTO;
    private ComunicacaoOutDTO comunicacaoOutDTO;
    private ComunicacaoOutDTO comunicacaoOutDTOUpdated;
    private ComunicacaoOutDTO comunicacaoOutDTOCanceled;
    private List<ComunicacaoOutDTO> comunicacaoListOutDTO;

    @BeforeEach
    public void setup() {
        comunicacaoEntity = ComunicacaoEntity.builder()
                .nomeDestinatario("Samuel")
                .emailDestinatario("samuel@gmail.com")
                .telefoneDestinatario("15996669999")
                .dataHoraEnvio(LocalDateTime.parse("2026-06-20T20:02:00"))
                .mensagem("Olá Samuel! Tudo bem?")
                .statusEnvio(StatusEnvioEnum.PENDENTE)
                .build();

        comunicacaoSavedEntity = ComunicacaoEntity.builder()
                .id(1L)
                .nomeDestinatario("Samuel")
                .emailDestinatario("samuel@gmail.com")
                .telefoneDestinatario("15996669999")
                .dataHoraEnvio(LocalDateTime.parse("2026-06-20T20:02:00"))
                .mensagem("Olá Samuel! Tudo bem?")
                .statusEnvio(StatusEnvioEnum.PENDENTE)
                .build();

        comunicacaoUpdatedEntity = ComunicacaoEntity.builder()
                .id(1L)
                .nomeDestinatario("Samuel")
                .emailDestinatario("samuel@gmail.com")
                .telefoneDestinatario("15996669999")
                .dataHoraEnvio(LocalDateTime.parse("2026-06-20T20:02:00"))
                .mensagem("Olá Samuel! Tudo bem?")
                .statusEnvio(StatusEnvioEnum.ENVIADO)
                .build();

        comunicacaoCanceledEntity = ComunicacaoEntity.builder()
                .id(1L)
                .nomeDestinatario("Samuel")
                .emailDestinatario("samuel@gmail.com")
                .telefoneDestinatario("15996669999")
                .dataHoraEnvio(LocalDateTime.parse("2026-06-20T20:02:00"))
                .mensagem("Olá Samuel! Tudo bem?")
                .statusEnvio(StatusEnvioEnum.CANCELADO)
                .build();

        comunicacaoListEntity = List.of(
                comunicacaoSavedEntity,
                ComunicacaoEntity.builder()
                        .id(2L)
                        .nomeDestinatario("Lucas")
                        .emailDestinatario("lucas@gmail.com")
                        .telefoneDestinatario("15996669998")
                        .dataHoraEnvio(LocalDateTime.parse("2026-06-21T17:22:00"))
                        .mensagem("Olá Lucas! Tudo bem?")
                        .statusEnvio(StatusEnvioEnum.PENDENTE)
                        .build()
        );

        comunicacaoInDTO = ComunicacaoInDTOFixture.build(
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.PENDENTE);

        comunicacaoOutDTO = ComunicacaoOutDTOFixture.build(
                1L,
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.PENDENTE);

        comunicacaoOutDTOUpdated = ComunicacaoOutDTOFixture.build(
                1L,
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.ENVIADO);

        comunicacaoOutDTOCanceled = ComunicacaoOutDTOFixture.build(
                1L,
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.CANCELADO);

        comunicacaoListOutDTO = List.of(
                comunicacaoOutDTO,
                ComunicacaoOutDTOFixture.build(
                        2L,
                        LocalDateTime.parse("2026-06-21T17:22:00"),
                        "Lucas",
                        "lucas@gmail.com",
                        "15996669998",
                        "Olá Lucas! Tudo bem?",
                        StatusEnvioEnum.PENDENTE
                )
        );
    }

    @Test
    @DisplayName("Deve agendar comunicação com sucesso")
    void deveAgendarComunicacaoComSucesso() {
        when(converter.toEntity(comunicacaoInDTO)).thenReturn(comunicacaoEntity);
        when(repository.save(comunicacaoEntity)).thenReturn(comunicacaoSavedEntity);
        when(converter.toDto(comunicacaoSavedEntity)).thenReturn(comunicacaoOutDTO);

        ComunicacaoOutDTO dto = comunicacaoService.agendarComunicacao(comunicacaoInDTO);

        assertAll(
                "Deve retornar o DTO correto",
                () -> assertEquals(comunicacaoOutDTO, dto),
                () -> assertNotNull(dto),
                () -> assertEquals(1L, dto.getId()),
                () -> assertEquals("Samuel", dto.getNomeDestinatario()),
                () -> assertEquals("samuel@gmail.com", dto.getEmailDestinatario()),
                () -> assertEquals("15996669999", dto.getTelefoneDestinatario()),
                () -> assertEquals(StatusEnvioEnum.PENDENTE, dto.getStatusEnvio())
        );

        verify(converter).toEntity(comunicacaoInDTO);
        verify(repository).save(comunicacaoEntity);
        verify(converter).toDto(comunicacaoSavedEntity);

        verify(repository, times(1)).save(any(ComunicacaoEntity.class));
    }

    @Test
    @DisplayName("Deve lançar BadRequestionException quando DTO for nulo")
    void deveGerarExcecaoQuandoDtoForNulo() {
        BadRequestException ex = assertThrows(
                BadRequestException.class,
                () -> comunicacaoService.agendarComunicacao(null)
        );

        assertEquals(
                "Erro ao agendar. Comunicado nulo ou inválido!",
                ex.getMessage()
        );

        verify(converter, never()).toEntity(any());
        verify(repository, never()).save(any());
        verify(converter, never()).toDto(any());
    }

    @Test
    @DisplayName("Deve buscar comunicação por ID com sucesso")
    void deveBuscarComunicacaoPorIdComSucesso() {
        when(repository.findById(1L)).thenReturn(Optional.of(comunicacaoSavedEntity));
        when(converter.toDto(comunicacaoSavedEntity)).thenReturn(comunicacaoOutDTO);

        ComunicacaoOutDTO dto = comunicacaoService.buscarComunicacaoPorId(1L);

        assertAll(
                "Deve retornar o DTO correto",
                () -> assertEquals(comunicacaoOutDTO, dto),
                () -> assertNotNull(dto),
                () -> assertEquals(1L, dto.getId()),
                () -> assertEquals("Samuel", dto.getNomeDestinatario()),
                () -> assertEquals("samuel@gmail.com", dto.getEmailDestinatario()),
                () -> assertEquals("15996669999", dto.getTelefoneDestinatario()),
                () -> assertEquals(StatusEnvioEnum.PENDENTE, dto.getStatusEnvio())
        );

        verify(repository).findById(1L);
        verify(converter).toDto(comunicacaoSavedEntity);
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Deve lançar NotFoundException quando ID não existe")
    void deveGerarExcecaoQuandoIdNaoExiste() {
        Long idInexistente = -1L;
        when(repository.findById(idInexistente)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(
                NotFoundException.class,
                () -> comunicacaoService.buscarComunicacaoPorId(idInexistente)
        );

        assertEquals(
                "Erro ao buscar. Comunicado com id: " + idInexistente + " não foi encontrado",
                ex.getMessage()
        );

        verify(repository).findById(idInexistente);
        verify(converter, never()).toEntity(any());
        verify(converter, never()).toDto(any());
    }

    @Test
    @DisplayName("Deve alterar status da comunicação com sucesso")
    void deveAlterarSituacaoDaComunicacaoPorId() {
        StatusEnvioEnum novoStatus = StatusEnvioEnum.ENVIADO;

        when(repository.findById(1L)).thenReturn(Optional.of(comunicacaoEntity));
        when(repository.save(comunicacaoEntity)).thenReturn(comunicacaoUpdatedEntity);
        when(converter.toDto(comunicacaoUpdatedEntity)).thenReturn(comunicacaoOutDTOUpdated);

        ComunicacaoOutDTO dto = comunicacaoService.alterarStatusComunicacaoPorId(1L, novoStatus);

        assertAll(
                "Deve atualizar o status do comunicado corretamente",
                () -> assertEquals(comunicacaoOutDTOUpdated, dto),
                () -> assertEquals(novoStatus, dto.getStatusEnvio()),
                () -> assertEquals(1L, dto.getId())
        );

        verify(repository).findById(1L);
        verify(repository).save(comunicacaoEntity);
        verify(converter).toDto(comunicacaoUpdatedEntity);

        verify(repository, times(1)).save(any(ComunicacaoEntity.class));
    }

    @Test
    @DisplayName("Deve lançar ConflictException quando comunicação já foi cancelada")
    void deveGerarExcecaoQuandoAlterarComunicacaoJaFoiCancelada() {
        when(repository.findById(1L)).thenReturn(Optional.of(comunicacaoCanceledEntity));

        ConflictException ex = assertThrows(
                ConflictException.class,
                () -> comunicacaoService.alterarStatusComunicacaoPorId(1L, StatusEnvioEnum.ENVIADO)
        );

        assertEquals(
                "Erro ao alterar. O comunicado com id: " + 1L + " já foi cancelado!",
                ex.getMessage()
        );

        verify(repository).findById(1L);
        verify(repository, never()).save(any());
        verify(converter, never()).toDto(any());
    }

    @Test
    @DisplayName("Deve cancelar comunicação com sucesso")
    void deveGerarExcecaoQuandoAlterarStatusDeIdInexistente() {
        Long idInexistente = -1L;

        when(repository.findById(idInexistente)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(
                NotFoundException.class,
                () -> comunicacaoService.alterarStatusComunicacaoPorId(idInexistente, StatusEnvioEnum.ENVIADO)
        );

        assertEquals(
                "Erro ao buscar. Comunicado com id: " + idInexistente  + " não foi encontrado",
                ex.getMessage()
        );

        verify(repository).findById(idInexistente);
        verify(repository, never()).save(any());
        verify(converter, never()).toDto(any());
    }

    @Test
    @DisplayName("Deve lançar ConflictException quando comunicação já estiver cancelada")
    void deveCancelarComunicacaoComSucesso() {
        when(repository.findById(1L)).thenReturn(Optional.of(comunicacaoEntity));
        when(repository.save(comunicacaoEntity)).thenReturn(comunicacaoCanceledEntity);
        when(converter.toDto(comunicacaoCanceledEntity)).thenReturn(comunicacaoOutDTOCanceled);

        ComunicacaoOutDTO dto = comunicacaoService.cancelarComunicacao(1L);

        assertAll(
                "Deve cancelar o comunicado corretamente",
                () -> assertEquals(comunicacaoOutDTOCanceled, dto),
                () -> assertEquals(StatusEnvioEnum.CANCELADO, dto.getStatusEnvio()),
                () -> assertEquals(1L, dto.getId())
        );

        verify(repository).findById(1L);
        verify(repository).save(comunicacaoEntity);
        verify(converter).toDto(comunicacaoCanceledEntity);

        verify(repository, times(1)).save(any(ComunicacaoEntity.class));
    }

    @Test
    @DisplayName("Deve lançar NotFoundException ao cancelar ID inexistente")
    void deveGerarExcecaoQuandoComunicacaoJaEstiverCancelada() {
        when(repository.findById(1L)).thenReturn(Optional.of(comunicacaoCanceledEntity));

        ConflictException ex = assertThrows(
                ConflictException.class,
                () -> comunicacaoService.cancelarComunicacao(1L)
        );

        assertEquals(
                "Erro ao cancelar. O comunicado com id: " + 1L + " já foi cancelado",
                ex.getMessage()
        );

        verify(repository).findById(1L);
        verify(converter, never()).toDto(any());
        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Deve buscar lista de comunicações por período com sucesso")
    void deveGerarExcecaoQuandoCancelarIdInexistente() {
        Long idInexistente = -1L;

        when(repository.findById(idInexistente)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(
                NotFoundException.class,
                () -> comunicacaoService.cancelarComunicacao(idInexistente)
        );

        assertEquals(
                "Erro ao buscar. Comunicado com id: " + idInexistente  + " não foi encontrado",
                ex.getMessage()
        );

        verify(repository).findById(idInexistente);
        verify(repository, never()).save(any());
        verify(converter, never()).toDto(any());
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não há comunicações no prazo")
    void deveBuscarListaComunicacaoPorPeriodoQuandoExistemComunicacaoes() {
        LocalDateTime dataInicio = LocalDateTime.parse("2026-06-01T00:00:00");
        LocalDateTime dataFinal = LocalDateTime.parse("2026-06-30T23:59:59");

        when(repository.findByDataHoraEnvioBetweenAndStatusEnvio(
                dataInicio, dataFinal, StatusEnvioEnum.PENDENTE
        )).thenReturn(comunicacaoListEntity);
        when(converter.toDto(comunicacaoListEntity.get(0))).thenReturn(comunicacaoListOutDTO.get(0));
        when(converter.toDto(comunicacaoListEntity.get(1))).thenReturn(comunicacaoListOutDTO.get(1));

        List<ComunicacaoOutDTO> dtos = comunicacaoService.buscarListaComunicacaoPorPeriodo(
                dataInicio, dataFinal);

        assertAll(
                () -> assertEquals(comunicacaoListOutDTO, dtos),
                () -> assertEquals(2, dtos.size()),
                () -> assertTrue(dtos.stream()
                        .allMatch(dto -> dto.getStatusEnvio() == StatusEnvioEnum.PENDENTE))
        );

        verify(repository).findByDataHoraEnvioBetweenAndStatusEnvio(
                dataInicio, dataFinal, StatusEnvioEnum.PENDENTE);
        verify(converter, times(2)).toDto(any(ComunicacaoEntity.class));
    }
}
