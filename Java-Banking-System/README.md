# PayTabs Banking System

## 1. Project Overview

The PayTabs Banking System is a simplified banking transaction processing application developed using Java and Spring Boot.

It demonstrates transaction routing, card validation, secure PIN verification, withdrawals, top-ups, transaction history, and role-based access control.

## 2. Technologies Used

- Java 21
- Spring Boot
- Maven
- Spring Security
- Thymeleaf
- HTML
- SHA-256
- In-memory storage using ConcurrentHashMap and CopyOnWriteArrayList

## 3. Project Architecture

The application contains two logical systems:

**Transaction Routing System**
- Receives transactions through `/transaction`.
- Checks supported card ranges.
- Routes supported transactions to the processing service.
- Rejects unsupported card ranges.

**Transaction Processing System**
- Validates card details.
- Verifies PIN using SHA-256 hashing.
- Checks card status and transaction amount.
- Processes withdrawals and top-ups.
- Records successful and failed transactions.

## 4. User Roles

**Super Admin**
- Views all banking transactions.
- Monitors transaction status and details.

**Customer**
- Views their own balance.
- Views their own transaction history.
- Initiates top-up transactions.

## 5. Demo Login Credentials

| Role | Username | Password |
|---|---|---|
| Super Admin | admin | Admin@123 |
| Customer | customer | Customer@123 |
| Customer 2 | customer2 | Arun@123 |

These are demonstration credentials only.

## 6. Sample Cards

| Cardholder | Card Number | PIN | Initial Balance |
|---|---|---|---|
| Priya | 4111111111111111 | 1234 | ₹10,000 |
| Arun | 4222222222222222 | 5678 | ₹5,000 |

PINs are stored as SHA-256 hashes, not plaintext.

## 7. Running the Application

### Prerequisites
- Java 21
- Maven Wrapper (included in the project)

### Start the application

Open a terminal in the project root directory and execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Open the application:

`http://localhost:8080`

### Build the project

```powershell
.\mvnw.cmd clean compile
```

## 8. API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/transaction` | Transaction routing |
| POST | `/api/transactions/process` | Process a transaction |
| POST | `/api/cards/validate` | Validate card and PIN |
| GET | `/api/transactions/balance/{cardNumber}` | View card balance |
| GET | `/api/transactions/history/{cardNumber}` | View card transaction history |
| GET | `/api/transactions/admin/all` | View all transactions (Admin) |
| GET | `/api/transactions/admin/dashboard` | Admin transaction dashboard |

### Example transaction request

POST `/transaction`

Form parameters:

```text
cardNumber=4111111111111111
pin=1234
type=TOPUP
amount=500
```

### Example withdrawal request

```text
cardNumber=4111111111111111
pin=1234
type=WITHDRAW
amount=500
```

For browser-based form requests, authenticate first and include the Spring Security CSRF token.

### Testing APIs with Postman

1. Open Postman.
2. Set the HTTP method to POST.
3. Enter the API endpoint: `http://localhost:8080/transaction`.
4. Open the Body tab.
5. Select `x-www-form-urlencoded`.
6. Add the following parameters:

| Key | Value |
|---|---|
| cardNumber | 4111111111111111 |
| pin | 1234 |
| type | TOPUP |
| amount | 500 |

7. Authenticate using the application's login session.
8. Include the session cookie and valid CSRF token.
9. Click Send.
10. Verify the transaction response.

Expected response:

`Transaction successful!`

For unsupported card testing, use card number `5111111111111111`.

Expected response:

`Card range not supported`

## 9. Security Features

- SHA-256 PIN hashing.
- Spring Security form-based authentication.
- Role-based access control.
- Customer card ownership verification.
- Customer-specific transaction history.
- CSRF protection.
- PIN validation through POST requests.

## 10. Testing

The following scenarios have been manually tested:

| Test Scenario | Expected Result |
|---|---|
| Successful top-up | Transaction successful |
| Successful withdrawal | Transaction successful |
| Insufficient balance | Transaction rejected |
| Incorrect PIN | Invalid PIN |
| Unsupported card range | Card range not supported |
| Valid card and PIN | Card validation successful |
| Invalid card and PIN | Validation rejected |
| Customer accesses another customer's balance | Access denied |
| Customer accesses another customer's history | Access denied |
| Admin views all transactions | All transactions displayed |

## 11. Storage

This project uses in-memory storage for cards and transactions.

Data resets when the application restarts. This is intentional for the assessment prototype.

## 12. Limitations

This is an educational proof-of-concept application. It does not use persistent database storage or production-grade banking infrastructure. SHA-256 PIN hashing follows the assessment requirement and should not be considered sufficient by itself for production banking security.

## 13. Conclusion

The project demonstrates a simplified banking workflow with transaction routing, card validation, secure PIN verification, transaction processing, transaction monitoring, and role-based access control.