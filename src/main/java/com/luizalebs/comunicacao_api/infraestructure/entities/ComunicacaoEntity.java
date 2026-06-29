package com.luizalebs.comunicacao_api.infraestructure.entities;

import com.luizalebs.comunicacao_api.infraestructure.enums.StatusEnvioEnum;
import lombok.*;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
@Entity
@EqualsAndHashCode
@Table(name = "comunicacao")
public class ComunicacaoEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hora_envio", nullable = false)
    private LocalDateTime dataHoraEnvio;

    @Column(name = "nome_destinatario", nullable = false)
    private String nomeDestinatario;

    @Column(name = "email_destinatario", nullable = false)
    private String emailDestinatario;

    @Column(name = "telefone_destinatario")
    private String telefoneDestinatario;

    @Column(name = "mensagem", nullable = false)
    private String mensagem;

    @Column(name = "status_envio", nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusEnvioEnum statusEnvio;

}
