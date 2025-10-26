# Banking Application

This is a simple banking application built with Java and Spring Boot.

## Features

- User registration and login
- Account management
- Fund transfers
- Transaction history

## Requirements

- Java 17+
- Maven
- PostgreSQL

## Setup

1. Clone the repository
2. Create a PostgreSQL database named `banking`
3. Update the `application.properties` file with your database credentials
4. Run the application using `mvn spring-boot:run`

## API

The API will be available at `http://localhost:8080`.

### Authentication

- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Login and get a JWT token

### Accounts

- `GET /api/accounts/{id}` - Get account details

### Transactions

- `POST /api/transactions/deposit` - Deposit funds
- `POST /api/transactions/withdraw` - Withdraw funds
- `POST /api/transactions/transfer` - Transfer funds
- `GET /api/transactions/{accountId}` - Get transaction history
