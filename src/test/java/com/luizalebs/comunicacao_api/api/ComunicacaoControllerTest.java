package com.luizalebs.comunicacao_api.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTOFixture;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTOFixture;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.business.service.ComunicacaoService;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.BadRequestException;
import com.luizalebs.comunicacao_api.infraestructure.expcetion.NotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
public class ComunicacaoControllerTest {

    @InjectMocks
    private ComunicacaoControllerImpl comunicacaoController;

    @Mock
    private ComunicacaoService service;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    private String url;

    private ComunicacaoInDTO comunicacaoInDTO;
    private ComunicacaoOutDTO comunicacaoOutDTO;
    private ComunicacaoOutDTO comunicacaoOutDTOUpdated;
    private ComunicacaoOutDTO comunicacaoOutDTOCanceled;
    private List<ComunicacaoOutDTO> comunicacaoListOutDTO;

    @BeforeEach
    void setUp() throws JsonProcessingException {
        mockMvc = MockMvcBuilders
                .standaloneSetup(comunicacaoController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();

        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());

        url = "/api/comunicacao";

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

        comunicacaoOutDTOCanceled = ComunicacaoOutDTOFixture.build(
                1L,
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.CANCELADO);

        comunicacaoOutDTOUpdated = ComunicacaoOutDTOFixture.build(
                1L,
                LocalDateTime.parse("2026-06-20T20:02:00"),
                "Samuel",
                "samuel@gmail.com",
                "15996669999",
                "Olá Samuel! Tudo bem?",
                StatusEnvioEnum.ENVIADO);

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
    @DisplayName("POST /agendar - Deve agendar comunicacao e retornar 201")
    void deveAgendarComunicacaoComSucessoERetornar201() throws Exception {
        when(service.agendarComunicacao(any(ComunicacaoInDTO.class))).thenReturn(comunicacaoOutDTO);

        String json = objectMapper.writeValueAsString(comunicacaoInDTO);

        mockMvc.perform(post(url + "/agendar")
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nomeDestinatario").value("Samuel"))
                .andExpect(jsonPath("$.emailDestinatario").value("samuel@gmail.com"))
                .andExpect(jsonPath("$.telefoneDestinatario").value("15996669999"))
                .andExpect(jsonPath("$.statusEnvio").value("PENDENTE"))
                .andExpect(jsonPath("$.mensagem").value("Olá Samuel! Tudo bem?"));

        verify(service).agendarComunicacao(any(ComunicacaoInDTO.class));
    }

    @Test
    @DisplayName("GET /{id} - Deve buscar comunicação por ID e retornar 200")
    void deveBuscarComunicacaoPorIdComSucessoERetornar200() throws Exception {
        when(service.buscarComunicacaoPorId(1L)).thenReturn(comunicacaoOutDTO);

        mockMvc.perform(get(url + "/{id}", 1L)
                    .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nomeDestinatario").value("Samuel"))
                .andExpect(jsonPath("$.emailDestinatario").value("samuel@gmail.com"))
                .andExpect(jsonPath("$.statusEnvio").value("PENDENTE"));

        verify(service).buscarComunicacaoPorId(1L);
    }

    @Test
    @DisplayName("PATCH /{id}/cancelar - Deve cancelar comunicação e retornar 200")
    void deveCancelarComunicacaoComSucessoERetornar200() throws Exception {
        when(service.cancelarComunicacao(1L)).thenReturn(comunicacaoOutDTOCanceled);

        mockMvc.perform(patch(url + "/{id}/cancelar", 1L)
                    .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nomeDestinatario").value("Samuel"))
                .andExpect(jsonPath("$.emailDestinatario").value("samuel@gmail.com"))
                .andExpect(jsonPath("$.statusEnvio").value("CANCELADO"));

        verify(service).cancelarComunicacao(1L);
    }

    @Test
    @DisplayName("PATCH /alterar - Deve alterar status e retornar 200")
    void deveAlterarStatusComSucessoERetornar200() throws Exception {
        when(service.alterarStatusComunicacaoPorId(1L, StatusEnvioEnum.ENVIADO)).thenReturn(comunicacaoOutDTOUpdated);

        mockMvc.perform(patch(url + "/alterar")
                    .param("id", "1")
                    .param("status", "ENVIADO")
                    .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nomeDestinatario").value("Samuel"))
                .andExpect(jsonPath("$.statusEnvio").value("ENVIADO"));

        verify(service).alterarStatusComunicacaoPorId(1L, StatusEnvioEnum.ENVIADO);
    }

    @Test
    @DisplayName("GET /periodo - Deve buscar comunicações por período e retornar 200")
    void deveBuscarListaComunicacaoPorPeriodoQuandoExistemComunicacaoesERetornar200() throws Exception {
        LocalDateTime dataInicio = LocalDateTime.parse("2026-06-01T00:00:00");
        LocalDateTime dataFinal = LocalDateTime.parse("2026-06-30T23:59:59");

        when(service.buscarListaComunicacaoPorPeriodo(dataInicio, dataFinal))
                .thenReturn(comunicacaoListOutDTO);

        mockMvc.perform(get(url + "/periodo")
                    .param("dataInicio", String.valueOf(dataInicio))
                    .param("dataFinal", String.valueOf(dataFinal))
                    .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].nomeDestinatario").value("Samuel"))
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].nomeDestinatario").value("Lucas"));

        verify(service).buscarListaComunicacaoPorPeriodo(dataInicio, dataFinal);
    }

    @Test
    @DisplayName("POST /agendar - Deve retornar 400 quando campos são inválidos")
    void deveRetornar400QuandoDTOForNulo() throws Exception {
        ComunicacaoInDTO dto = new ComunicacaoInDTO();

        when(service.agendarComunicacao(dto))
                .thenThrow(new BadRequestException("Comunicado nulo ou inválido!"));

        String json = objectMapper.writeValueAsString(dto);

        mockMvc.perform(post(url + "/agendar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.error").value("Bad Request"))
                .andExpect(jsonPath("$.message").value("Comunicado nulo ou inválido!"))
                .andExpect(jsonPath("$.timestamp").exists());

        verify(service).agendarComunicacao(dto);
    }

    @Test
    @DisplayName("GET /{id} - Deve retornar 404 quando ID não encontrado")
    void deveRetornar404QuandoIdNaoEncontrado() throws Exception {
        Long idInexistente = -1L;

        when(service.buscarComunicacaoPorId(idInexistente))
                .thenThrow(new NotFoundException("Comunicado não encontrado!"));

        mockMvc.perform(get(url + "/{id}", idInexistente)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value("Not Found"))
                .andExpect(jsonPath("$.message").value("Comunicado não encontrado!"))
                .andExpect(jsonPath("$.timestamp").exists());

        verify(service).buscarComunicacaoPorId(idInexistente);
    }

}