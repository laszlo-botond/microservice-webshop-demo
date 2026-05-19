# Microservice Book Store Demo

A distributed microservice demo application built with:

- Spring Boot
- RabbitMQ
- React + TypeScript
- Docker Compose
- MySQL
- PostgreSQL

The project demonstrates:

- Database-per-service pattern
- Event-driven architecture
- Saga choreography
- Asynchronous communication
- Containerized microservices

---

# Architecture

```text
- Frontend (React)
- Services
    ├── Order Service
    ├── Payment Service
    └── Review Service
- Databases
    ├── OrderDB
    ├── PaymentDB
    └── ReviewDB
- RabbitMQ
```
Each service owns its own database.

---

# Services

## Frontend

React + TypeScript web application.

Features:
- Browse books
- Create orders
- Write reviews
- View order status
- View review validation status
- Notifications for rejected reviews

---

## Order Service

Spring Boot microservice responsible for:

- Managing orders
- Persisting orders in MySQL
- Publishing `OrderCreatedEvent`
- Receiving payment events
- Validating reviews

Database:
- MySQL

---

## Payment Service

Spring Boot microservice responsible for:

- Processing payments
- Simulating payment approval/rejection
- Publishing payment result events

Database:
- MySQL

---

## Review Service

Spring Boot microservice responsible for:

- Managing reviews
- Persisting reviews in PostgreSQL
- Publishing review validation requests
- Receiving validation results

Business rule:
- A review is approved only if a confirmed order exists for the same book.

Database:
- PostgreSQL

---

# Messaging

RabbitMQ is used for asynchronous communication.

Queues:

- `order.created.queue`
- `payment.processed.queue`
- `review.created.queue`
- `review.validation.result.queue`

---

# Technologies

## Backend

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring AMQP
- Gradle

## Frontend

- React
- TypeScript
- Vite
- Axios

## Infrastructure

- Docker
- Docker Compose
- RabbitMQ
- MySQL
- PostgreSQL

---

# Event Flow

## Order Flow

```text
Create Order
    ↓
OrderCreatedEvent
    ↓
Payment Service
    ↓
PaymentProcessedEvent
    ↓
Order status updated
```

---

## Review Flow

```text
Create Review
    ↓
ReviewCreatedEvent
    ↓
Order Service validation
    ↓
ReviewValidationResultEvent
    ↓
Review status updated
```

---

# Running the Project

## Start all services

```bash
docker-compose up --build
```

---

# Frontend URL

```text
http://localhost:3000
```

---

# Design Patterns

## Database per Service

Each microservice owns its own database.

Benefits:
- Loose coupling
- Independent deployment
- Independent scaling

---

## Saga Pattern

The application uses choreography-based saga.

Services communicate through events instead of distributed transactions.

---

## Event-Driven Architecture

Services exchange immutable domain events using RabbitMQ.

---

# Notes

This project is intended for educational and presentation purposes to demonstrate modern microservice architecture concepts.
