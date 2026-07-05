# API de Comunicação

Microserviço desenvolvido com **Spring Boot** responsável pelo gerenciamento de comunicações agendadas.

A API permite:

* agendar uma comunicação;
* consultar comunicações pendentes por período;
* alterar o status de uma comunicação;
* cancelar um agendamento.

O envio da mensagem é realizado por serviços externos (E-mail, SMS, Push ou WhatsApp), que consomem as informações disponibilizadas por esta API.

---

# Endpoints

## 1. Agendar comunicação

**POST** `/api/comunicacao`

Cria um novo agendamento de comunicação.

### Corpo da requisição

```json
{
  "dataHoraEnvio": "2026-07-05T13:25:00",
  "nomeDestinatario": "Teste",
  "emailDestinatario": "teste@email.com",
  "telefoneDestinatario": "15999999999",
  "mensagem": "Mensagem de teste"
}
```

### Resposta

```json
{
  "id": 1,
  "dataHoraEnvio": "2026-07-05T13:25:00",
  "nomeDestinatario": "Teste",
  "emailDestinatario": "teste@email.com",
  "telefoneDestinatario": "15999999999",
  "mensagem": "Mensagem de teste",
  "statusEnvio": "PENDENTE"
}
```

---

## 2. Buscar comunicações pendentes por período

**GET** `/api/comunicacao/periodo`

Retorna todas as comunicações com status **PENDENTE** dentro do período informado.

### Parâmetros

| Parâmetro  | Tipo          | Exemplo             |
| ---------- | ------------- | ------------------- |
| dataInicio | LocalDateTime | 2026-07-05T13:00:00 |
| dataFinal  | LocalDateTime | 2026-07-05T14:00:00 |

### Exemplo

```text
GET /api/comunicacao/periodo?dataInicio=2026-07-05T13:00:00&dataFinal=2026-07-05T14:00:00
```

### Resposta

```json
[
  {
    "id": 1,
    "dataHoraEnvio": "2026-07-05T13:25:00",
    "nomeDestinatario": "Teste",
    "emailDestinatario": "teste@email.com",
    "telefoneDestinatario": "15999999999",
    "mensagem": "Mensagem de teste",
    "statusEnvio": "PENDENTE"
  }
]
```

---

## 3. Alterar status de uma comunicação

**PATCH** `/api/comunicacao/alterar`

Atualiza o status de uma comunicação.

### Parâmetros

| Parâmetro | Tipo            |
| --------- | --------------- |
| id        | Long            |
| status    | StatusEnvioEnum |

### Exemplo

```text
PATCH /api/comunicacao/alterar?id=1&status=ENVIADO
```

### Resposta

```json
{
  "id": 1,
  "dataHoraEnvio": "2026-07-05T13:25:00",
  "nomeDestinatario": "Teste",
  "emailDestinatario": "teste@email.com",
  "telefoneDestinatario": "15999999999",
  "mensagem": "Mensagem de teste",
  "statusEnvio": "ENVIADO"
}
```

---

## 4. Cancelar comunicação

**PATCH** `/api/comunicacao/{id}/cancelar`

Cancela uma comunicação agendada.

### Parâmetros

| Parâmetro | Tipo |
| --------- | ---- |
| id        | Long |

### Exemplo

```text
PATCH /api/comunicacao/1/cancelar
```

### Resposta

```json
{
  "id": 1,
  "dataHoraEnvio": "2026-07-05T13:25:00",
  "nomeDestinatario": "Teste",
  "emailDestinatario": "teste@email.com",
  "telefoneDestinatario": "15999999999",
  "mensagem": "Mensagem de teste",
  "statusEnvio": "CANCELADO"
}
```

---

# Tecnologias utilizadas

* Java 21
* Spring Boot 3.3.0
* Spring Data JPA
* Spring Web
* OpenFeign
* MapStruct
* MySQL
* H2 Database (testes)
* JUnit 5
* Mockito
* Docker
