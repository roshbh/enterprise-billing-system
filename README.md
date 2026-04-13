## Enterprise Billing System – Billing Service

A backend microservice built using **Spring Boot** that manages invoice creation and retrieval. This project demonstrates a clean, production-ready architecture with database integration, validation, API documentation, and event-driven design (Kafka ready).

## Tech Stack

* Java 17
* Spring Boot 3.2.5
* Spring Data JPA
* PostgreSQL (Docker)
* Maven
* Swagger (OpenAPI)
* Kafka (Event-driven architecture – in progress)

---

## Project Structure

controller → Handles REST APIs  
service    → Business logic  
repository → Database access (JPA)  
model      → Entity classes  
dto        → Request/Response objects  
config     → Configuration (Exception handling, etc.)


## Features

### Invoice Management API

* Create Invoice
* Fetch All Invoices

### Database Integration

* PostgreSQL running in Docker
* Data persisted using Spring Data JPA

### Input Validation

* Ensures valid customer name and amount
* Uses `@NotBlank`, `@NotNull`, `@Positive`

### Global Exception Handling

* Clean API error responses
* Centralized error management

### Swagger API Documentation

* Interactive API testing via browser
* No need for Postman

## API Endpoints

### ➤ Create Invoice

</>http POST /api/invoices

**Request Body:**

</>json: 
{
  "customerName": "Roshan",
  "amount": 200
}

### ➤ Get All Invoices

</> http GET /api/invoices

## Swagger UI

Access API documentation:
http://localhost:8080/swagger-ui/index.html

## Running the Application

### 1️⃣ Start PostgreSQL (Docker)

bash
docker compose up -d

### 2️⃣ Run Spring Boot App

bash: 
mvn spring-boot:run

### 3️⃣ Access APIs

* Swagger UI → [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
* API Docs → [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Architecture Flow

Controller → Service → Repository → Database

## Upcoming Enhancements

* Kafka Integration (Event-driven architecture)
* Notification Microservice
* Logging & Monitoring
* Security (JWT Authentication)

## Author

**Roshan Bhattarai**
Software Developer | Full Stack Engineer

