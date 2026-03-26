# Auto-Vulner Finance App

A simple finance REST API built with **Spring Boot 3.4** + **Gradle** + **Java 21**.

## Features

- Create bank accounts
- View account details & balances
- Transfer money between accounts
- View transaction history
- H2 in-memory database with web console
- **Dependabot** configured for automatic vulnerability detection

## Prerequisites

- **JDK 21** or later
- No Gradle installation needed (wrapper included)

## Run

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)   # macOS
./gradlew bootRun
```

The app starts at **http://localhost:8080**.

## API Endpoints

| Method | URL                                       | Description              |
|--------|-------------------------------------------|--------------------------|
| POST   | `/api/accounts`                           | Create an account        |
| GET    | `/api/accounts`                           | List all accounts        |
| GET    | `/api/accounts/{accountNumber}`           | Get account details      |
| POST   | `/api/transfers`                          | Transfer money           |
| GET    | `/api/accounts/{accountNumber}/transactions` | Transaction history   |

### Example: Create Account

```bash
curl -X POST http://localhost:8080/api/accounts \
  -H 'Content-Type: application/json' \
  -d '{"ownerName": "Alice", "initialBalance": 1000}'
```

### Example: Transfer Money

```bash
curl -X POST http://localhost:8080/api/transfers \
  -H 'Content-Type: application/json' \
  -d '{"fromAccountNumber": "XXXXXXXX", "toAccountNumber": "YYYYYYYY", "amount": 250, "description": "Rent"}'
```

## H2 Database Console

Visit **http://localhost:8080/h2-console** and use:
- JDBC URL: `jdbc:h2:mem:financedb`
- User: `sa`
- Password: *(empty)*

## Dependabot

The `.github/dependabot.yml` is configured to:
- Scan **Gradle** dependencies weekly (Mondays)
- Scan **GitHub Actions** workflows weekly
- Auto-create PRs with security/dependency labels

Push this repo to GitHub and Dependabot will start working automatically.

## Build & Test

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 21)
./gradlew clean build
```

