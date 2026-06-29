package com.luizalebs.comunicacao_api.api;

import com.luizalebs.comunicacao_api.business.dto.ComunicacaoInDTO;
import com.luizalebs.comunicacao_api.business.dto.ComunicacaoOutDTO;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Comunicação", description = "Gerencia o envio de mensagens de diferentes maneiras")
public interface ComunicacaoController {

    @Operation(
            summary = "Agendar envio de mensagens", description = "Cria um agendamento de envio de mensagem",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Agendamento criado com sucesso"),
                    @ApiResponse(responseCode = "400", description = "Erro ao agendar. Comunicado nulo ou invalido!")
    })
    ResponseEntity<ComunicacaoOutDTO> agendar(ComunicacaoInDTO dto);

    @Operation(
            summary = "Buscar status de envio de mensagem", description = "Busca o status de envio de mensagem a partir do id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Status da mensagem encontrado com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Erro ao buscar. Comunicado não foi encontrado")
            })
    ResponseEntity<ComunicacaoOutDTO> buscarStatus(Long id);

    @Operation(
            summary = "Cancelar envio de mensagem", description = "Cancela o envio de mensagem a partir do id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Agendamento cancelado com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Erro ao buscar. Comunicado não foi encontrado"),
                    @ApiResponse(responseCode = "409", description = "Erro ao alterar. Comunicado já está cancelado")
            })
    ResponseEntity<ComunicacaoOutDTO> cancelarStatus(Long id);

    @Operation(
            summary = "Alterar status do envio da mensagem", description = "Altera o status do envio de mensagem a partir do id",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Status agendamento alterado  com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Erro ao buscar. Comunicado não foi encontrado"),
                    @ApiResponse(responseCode = "409", description = "Erro ao alterar. Comunicado está cancelado e não pode ser alterado")
            })
    ResponseEntity<ComunicacaoOutDTO> alterarStatus(Long id, StatusEnvioEnum status);

    @Operation(
            summary = "Procura mensagens pendentes em um periodo", description = "Lista mensagens pendente entre uma data de inicio e uma data de termino",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Mensagens listadas com sucesso")
            })
    ResponseEntity<List<ComunicacaoOutDTO>> buscarMensagemPorPeriodo(LocalDateTime dataInicio, LocalDateTime dataFinal);
}
