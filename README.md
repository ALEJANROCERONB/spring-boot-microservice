<div align="center">

# ☕ Logistics Microservice — Spring Boot 3

**Production-grade REST microservice with JPA, Spring Security and JWT**

[![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/21/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://postgresql.org)
[![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)](https://maven.apache.org)

<img src="https://raw.githubusercontent.com/andreasbm/readme/master/assets/lines/rainbow.png" alt="-----------------------------------------------------" />

</div>

## ✨ Features

- 🔐 **Spring Security + JWT** — stateless authentication
- 📦 **Shipments CRUD** — with pagination and status filtering
- ✅ **Bean Validation** — `@Valid` on all request bodies (Java records)
- 🏗️ **Lombok** — zero boilerplate entity & service classes
- 🗄️ **JPA/Hibernate** — Postgres with auto schema management

## 📡 API Reference

| Method | Route | Description |
|--------|-------|-------------|
| GET | `/api/shipments?status=PENDING&page=0&size=20` | List with filter + pagination |
| GET | `/api/shipments/{id}` | Get shipment |
| POST | `/api/shipments` | Create shipment |
| PATCH | `/api/shipments/{id}/status` | Update status |
| DELETE | `/api/shipments/{id}` | Delete shipment |

### Shipment Statuses
`PENDING` → `IN_TRANSIT` → `DELIVERED` / `CANCELLED`

### Create Shipment Body
```json
{
  "origin": "Bogotá",
  "destination": "Medellín",
  "driver": "Juan Pérez",
  "cargo": "Electronics",
  "weightKg": 150.0
}
```

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 21 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security + JJWT |
| ORM | Spring Data JPA / Hibernate |
| Database | PostgreSQL |
| Build | Maven |
| Utilities | Lombok |

## 🚀 Getting Started

```bash
# Configure src/main/resources/application.properties:
# spring.datasource.url=jdbc:postgresql://localhost:5432/logistics
# spring.datasource.username=postgres
# spring.datasource.password=your-password

./mvnw spring-boot:run
```

## 📁 Project Structure

```
src/main/java/com/alejanroceron/logistics/
├── LogisticsApplication.java    # Spring Boot entry point
├── Shipment.java                # JPA Entity + Lombok
├── ShipmentStatus.java          # Enum: PENDING, IN_TRANSIT, DELIVERED, CANCELLED
├── ShipmentRequest.java         # Validated record DTO
├── ShipmentRepository.java      # JpaRepository + custom queries
├── ShipmentService.java         # Business logic
└── ShipmentController.java      # REST controller with pagination
```

---

<div align="center">
Made with ❤️ by <a href="https://alejandrocerondev.com">Alejandro Cerón</a>
</div>
