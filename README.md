# superapp-api

API de apoio para a jornada de **Transferência via Pix** de um super-app bancário.

Este projeto é um mock de backend: não há banco de dados real. Todos os dados
(contas, saldos e contatos) ficam em memória na classe
[`FakeDataStore`](src/main/java/com/superapp/api/data/FakeDataStore.java) e são
reiniciados sempre que a aplicação é reiniciada.

## Stack

- Java 17
- Spring Boot 3.3.5 (Web + Validation)
- Maven

## Estrutura do projeto

```
src/main/java/com/superapp/api/
├── controller/   # Endpoints REST (Account, Contact, Pix)
├── service/      # Regras de negócio
├── model/        # Entidades de domínio (Account, Contact, PixKeyType)
├── dto/          # Objetos de request/response da API
├── data/         # FakeDataStore: dados mockados em memória
└── exception/    # Exceções de negócio + tratamento global de erros
```

## Como rodar localmente

Pré-requisitos: JDK 17+ e Maven (ou use o wrapper `mvnw`, se disponível).

```bash
# subir a aplicação
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`.

Para gerar o jar e rodar manualmente:

```bash
mvn clean package
java -jar target/superapp-api-0.0.1-SNAPSHOT.jar
```

## Dados mockados

- **Conta do usuário logado** (usada como remetente em toda transferência Pix): `id = 1`, saldo inicial `R$ 4120.58`.
- Outras contas (`id = 2`, `id = 3`) existem apenas para teste do endpoint de saldo.
- 5 contatos salvos com diferentes tipos de chave Pix (CPF, CNPJ, e-mail, telefone, chave aleatória).

## Endpoints

### `GET /accounts/{id}/balance`

Retorna o saldo de uma conta.

```bash
curl http://localhost:8080/accounts/1/balance
```

```json
{
  "accountId": 1,
  "balance": 4120.58
}
```

Se a conta não existir, retorna `404 Not Found`.

### `GET /contacts`

Lista os destinatários salvos.

```bash
curl http://localhost:8080/contacts
```

```json
[
  { "id": 1, "name": "Joana Lima", "pixKeyType": "EMAIL", "pixKey": "joana.lima@email.com" },
  { "id": 2, "name": "Carlos Souza", "pixKeyType": "CPF", "pixKey": "123.456.789-00" }
]
```

### `POST /pix/transfer`

Realiza uma transferência Pix a partir da conta do usuário logado (`id = 1`)
para um contato salvo.

```bash
curl -X POST http://localhost:8080/pix/transfer \
  -H "Content-Type: application/json" \
  -d '{"recipientId": 1, "amount": 150.00}'
```

Resposta em caso de sucesso (`200 OK`):

```json
{
  "transactionId": "d290f1ee-6c54-4b01-90e6-d701748f0851",
  "status": "SUCCESS",
  "recipientId": 1,
  "recipientName": "Joana Lima",
  "amount": 150.00,
  "remainingBalance": 3970.58
}
```

## Tratamento de erros

Todas as respostas de erro seguem o formato:

```json
{
  "timestamp": "2026-08-12T13:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Saldo insuficiente para realizar esta transferencia"
}
```

| Cenário                                   | Status HTTP |
|--------------------------------------------|-------------|
| Saldo insuficiente na transferência Pix     | `400 Bad Request` |
| Corpo da requisição inválido (ex: `amount` ausente ou negativo) | `400 Bad Request` |
| Destinatário (`recipientId`) inexistente    | `404 Not Found` |
| Conta (`GET /accounts/{id}/balance`) inexistente | `404 Not Found` |
| Erro inesperado                             | `500 Internal Server Error` |
