# Spring Boot Logistics Microservice ☕

REST microservice for shipment management built with Spring Boot 3, JPA, and PostgreSQL.

## Features

- 🔐 Spring Security + JWT
- 📦 Shipments CRUD with pagination and status filtering
- 🗄️ JPA/Hibernate with PostgreSQL
- ✅ Bean Validation (@Valid, records)
- 🏗️ Lombok for boilerplate reduction

## Tech Stack

Java 21 · Spring Boot 3.2 · Spring Data JPA · Spring Security · PostgreSQL · Lombok · Maven

## Getting Started

```bash
# Configure application.properties
./mvnw spring-boot:run
```

## application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/logistics
spring.datasource.username=postgres
spring.datasource.password=your-password
spring.jpa.hibernate.ddl-auto=update
jwt.secret=your-jwt-secret
```

## API Endpoints

| Method | Route | Description |
|--------|-------|-------------|
| GET | /api/shipments?status=PENDING | List with filter + pagination |
| GET | /api/shipments/{id} | Get one |
| POST | /api/shipments | Create |
| PATCH | /api/shipments/{id}/status | Update status |
| DELETE | /api/shipments/{id} | Delete |
