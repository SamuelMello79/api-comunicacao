package com.luizalebs.comunicacao_api.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.luizalebs.comunicacao_api.infraestructure.enums.ModoEnvioEnum;
import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class ComunicacaoInDTO implements Serializable {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private Date dataHoraEnvio;
    @NotBlank(message = "Nome do destinatário não pode estar em branco")
    private String nomeDestinatario;
    @NotBlank(message = "Email do destinatário não pode estar em branco")
    @Email(message = "Email do destinatário precisa ser um email válido")
    private String emailDestinatario;
    @NotBlank(message = "Numero do destino não pode estar em branco")
    private String telefoneDestinatario;
    @NotBlank(message = "Mensagem não pode estar estar em branco")
    private String mensagem;
    @NotNull(message = "Modo de envio não pode ser nulo")
    private ModoEnvioEnum modoDeEnvio;
    @JsonIgnore
    private StatusEnvioEnum statusEnvio;
}
