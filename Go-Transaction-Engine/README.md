# PayTabs Transaction Processing Engine

## 1. Project Overview

The PayTabs Transaction Processing Engine is a lightweight banking transaction application developed using Go.

It provides REST APIs to process card transactions, validate cards and PINs, retrieve account balances, and view transaction history.

The application uses in-memory storage and Go standard libraries.

## 2. Technologies Used

- Go 1.27.4
- Go standard library
- REST API
- JSON
- SHA-256 hashing
- In-memory storage
- VS Code

## 3. Project Structure

paytabs-go-engine/
|-- main.go
|-- go.mod
|-- README.md
|-- models/
|   |-- card.go
|   |-- transaction.go
|-- services/
|   |-- card_service.go
|   |-- transaction_service.go
|   |-- transaction_service_test.go
|-- handlers/
|   |-- transaction_handler.go
|-- storage/
    |-- memory.go

## 4. Features

- Card number validation
- Active and blocked card verification
- SHA-256 PIN hashing and verification
- Withdrawal and top-up transactions
- Balance retrieval
- Transaction history
- Transaction logging
- Invalid amount and transaction type validation
- Insufficient balance validation
- JSON API responses

## 5. Sample Test Cards

| Card Number | Card Holder | PIN | Initial Balance | Status |
|---|---|---|---:|---|
| 4111111111111111 | Priya | 1234 | 10000 | ACTIVE |
| 4222222222222222 | Arun | 5678 | 5000 | ACTIVE |
| 4333333333333333 | Test User | 9999 | 3000 | BLOCKED |

These are demonstration credentials for the assessment prototype.

## 6. How to Run

Make sure Go is installed.

Check the Go version:

```bash
go version
```

Navigate to the project directory:

```bash
cd paytabs-go-engine
```

Run the application:

```bash
go run .
```

The server listens at:

```text
http://localhost:8081
```

## 7. API Endpoints

### A. Process Transaction

**Method:** POST

**Endpoint:** `/api/transaction`

Example request:

```json
{
  "cardNumber": "4111111111111111",
  "pin": "1234",
  "type": "TOPUP",
  "amount": 500
}
```

Supported transaction types:
- TOPUP
- WITHDRAW

### B. Retrieve Card Balance

**Method:** GET

`/api/card/balance/{cardNumber}`

Example:

`http://localhost:8081/api/card/balance/4111111111111111`

### C. Retrieve Transaction History

**Method:** GET

`/api/card/transactions/{cardNumber}`

Example:

`http://localhost:8081/api/card/transactions/4111111111111111`

## 8. Response Codes

| Code | Description |
|---|---|
| 00 | Transaction successful |
| 05 | Invalid card, amount, or transaction type |
| 06 | Invalid PIN |
| 99 | Insufficient balance |

## 9. Security Implementation

- PINs are hashed using SHA-256.
- Plaintext PINs are not stored in card records.
- PIN hashes are excluded from JSON responses.
- Blocked cards cannot process transactions.
- Transaction records do not contain PIN information.

**Note:** SHA-256 is implemented as required by this assessment. Production payment systems require stronger PIN-security mechanisms, appropriate key management, and secure payment infrastructure.

## 10. Testing

The following scenarios have been manually tested through the REST API:

- Successful top-up
- Successful withdrawal
- Balance retrieval
- Transaction history retrieval
- Invalid card
- Incorrect PIN
- Blocked card
- Insufficient balance
- Invalid transaction type

Automated service tests are implemented in `services/transaction_service_test.go`.

The following commands completed successfully:

```bash
go test ./...
go build ./...
go vet ./...
```

All automated service tests passed successfully.

## 11. Storage

The application uses in-memory storage through Go maps and slices protected by a mutex.

Transaction and card data are reset when the application restarts. Persistent database storage is outside the scope of this prototype.

## 12. Conclusion

This project demonstrates a basic Go-based transaction processing engine with card validation, PIN verification, transaction processing, balance management, and transaction history APIs.