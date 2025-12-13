# API de comunicação
Um microserviço desenvolvido com o framework Spring responsável por receber e comunicar outros microserviços de envio de mensagem para o envio de Emails, SMS, Push e Whatsapp.

---

## Endpoints da Aplicação

1. **POST /api/comunicacao:** cria um agendamento de envio de mensagem
Body da requisição
```json
  {
    "dataHoraEnvio": "yyyy-MM-dd HH:mm:ss",
    "nomeDestinatario": "null",
    "emailDestinario": "null",
    "telefoneDestinatario": "null",
    "mensagem": "null",
    "modoDeEnvio": "null"
  }
```
Resposta da requisição:
```json
  {
    "dataHoraEnvio": "yyyy-MM-dd HH:mm:ss",
    "nomeDestinatario": "null",
    "emailDestinario": "null",
    "telefoneDestinatario": "null",
    "mensagem": "null",
    "modoDeEnvio": "null",
    "statusEnvio": "null"
  }
```

2. **PATCH /api/comunicacao:** busca o status de envio de mensagem a partir do email do destinatário
A requisição precisa que seja passado o email do destinatário como parametro:

Rota final: `/api/comunicacao?email={email}`

Resposta da requisição:
```json
  {
  "dataHoraEnvio": "yyyy-MM-dd HH:mm:ss",
  "nomeDestinatario": "null",
  "emailDestinario": "null",
  "telefoneDestinatario": "null",
  "mensagem": "null",
  "modoDeEnvio": "null",
  "statusEnvio": "null"
}
```

3. **GET /api/comunicacao:** cancela o envio de mensagem a partir do email do destinatário
A requisição precisa que seja passado o email do destinatário como parametro:

Rota final: `/api/comunicacao?email={email}`

Resposta da requisição:
```json
  {
      "dataHoraEnvio": "yyyy-MM-dd HH:mm:ss",
      "nomeDestinatario": "null",
      "emailDestinario": "null",
      "telefoneDestinatario": "null",
      "mensagem": "null",
      "modoDeEnvio": "null",
      "statusEnvio": "CANCELADO"
    }
```


## Ferramentas utilizadas
- Java 17 -> Linguagem de programação
- Spring Boot 3.3.0 -> Framework utilizado
- MySQL -> Banco de dados
- Docker -> Containerização do microserviço


