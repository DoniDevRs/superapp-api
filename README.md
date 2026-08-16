# superapp-api

Supporting API for the **Pix Transfer** journey of a banking super-app.

This project is a backend mock: there is no real database. All data
(accounts, balances, and contacts) lives in memory in the
[`FakeDataStore`](src/main/java/com/superapp/api/data/FakeDataStore.java) class and is
reset every time the application restarts.

## Stack

- Java 17
- Spring Boot 3.3.5 (Web + Validation)
- Maven

## Project structure

```
src/main/java/com/superapp/api/
├── controller/   # REST endpoints (Account, Contact, Pix)
├── service/      # Business rules
├── model/        # Domain entities (Account, Contact, PixKeyType)
├── dto/          # API request/response objects
├── data/         # FakeDataStore: mocked in-memory data
└── exception/    # Business exceptions + global error handling
```

## Running locally

Prerequisites: JDK 17+ and Maven (or use the `mvnw` wrapper, if available).

```bash
# start the application
mvn spring-boot:run
```

The API runs on `http://localhost:8080`.

To build the jar and run it manually:

```bash
mvn clean package
java -jar target/superapp-api-0.0.1-SNAPSHOT.jar
```

## Mocked data

- **Logged-in user's account** (used as sender in every Pix transfer): `id = 1`, initial balance `R$ 4120.58`.
- Other accounts (`id = 2`, `id = 3`) exist only for testing the balance endpoint.
- 5 saved contacts with different Pix key types (CPF, CNPJ, email, phone, random key).

## Endpoints

### `GET /accounts/{id}/balance`

Returns the balance of an account.

```bash
curl http://localhost:8080/accounts/1/balance
```

```json
{
  "accountId": 1,
  "balance": 4120.58
}
```

If the account does not exist, returns `404 Not Found`.

### `GET /contacts`

Lists the saved recipients.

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

Performs a Pix transfer from the logged-in user's account (`id = 1`)
to a saved contact.

```bash
curl -X POST http://localhost:8080/pix/transfer \
  -H "Content-Type: application/json" \
  -d '{"recipientId": 1, "amount": 150.00}'
```

Response on success (`200 OK`):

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

## Error handling

All error responses follow this format:

```json
{
  "timestamp": "2026-08-12T13:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Insufficient balance to complete this transfer"
}
```

| Scenario                                    | HTTP Status |
|--------------------------------------------|-------------|
| Insufficient balance for a Pix transfer     | `400 Bad Request` |
| Invalid request body (e.g. missing or negative `amount`) | `400 Bad Request` |
| Recipient (`recipientId`) does not exist    | `404 Not Found` |
| Account (`GET /accounts/{id}/balance`) does not exist | `404 Not Found` |
| Unexpected error                            | `500 Internal Server Error` |
