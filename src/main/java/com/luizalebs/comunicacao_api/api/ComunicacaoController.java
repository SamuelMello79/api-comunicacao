package com.luizalebs.comunicacao_api.api;

import com.luizalebs.comunicacao_api.api.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.api.dto.ComunicacaoOutDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(name = "Comunicação", description = "Gerencia o envio de mensagens de diferentes maneiras")
public interface ComunicacaoController {

    @Operation(
            summary = "Agendar envio de mensagens", description = "Cria um agendamento de envio de mensagem",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Agendamento salvo com sucesso")
    })
    ResponseEntity<ComunicacaoOutDTO> agendar(ComunicacaoInDTO dto);

    @Operation(
            summary = "Buscar status de envio de mensagem", description = "Busca o status de envio de mensagem a partir do email do destinatário",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Status da mensagem encontrado com sucesso")
            })
    ResponseEntity<ComunicacaoOutDTO> buscarStatus(String emailDestinatario);

    @Operation(
            summary = "Cancelar envio de mensagem", description = "Cancela o envio de mensagem a partir do email do destinatário",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Agendamento cancelado com sucesso")
            })
    ResponseEntity<ComunicacaoOutDTO> cancelarStatus(String emailDestinatario);
}
