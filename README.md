# HomeEase – Household Services Booking Platform

HomeEase is a microservices-based household services booking platform designed to connect customers with verified service professionals for services such as cleaning, cooking, plumbing, electrical repairs, and laundry.

The platform aims to simplify household service discovery, booking, payment, and service management.

## Project Status

🚧 Currently under development.

## Technology Stack

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs
- JWT Authentication
- Maven

### Database
- MySQL 8

### Development Tools
- IntelliJ IDEA
- Git & GitHub
- Postman
- Docker (planned)

## Microservices Architecture

| Service | Port | Responsibility |
|---|---:|---|
| API Gateway | 8080 | API routing |
| Identity Service | 8081 | Registration, login and JWT |
| User Service | 8082 | Customer profile management |
| Society Service | 8083 | Society management |
| Worker Service | 8084 | Service professional management |
| Service Catalog | 8085 | Household service listings |
| Booking Service | 8086 | Booking management |
| Payment Service | 8087 | Payment processing |
| Notification Service | 8088 | Notifications |
| Review Service | 8089 | Ratings and reviews |

*The services listed above represent the planned architecture. Identity Service is currently under implementation.*

## Implemented Features

### Identity Service
- User registration
- User login
- BCrypt password encryption
- JWT token generation
- JWT authentication filter
- Role-based authorities
- Global exception handling
- MySQL integration
- Input validation

## Project Structure

```text
HomeEase/
│
├── README.md
├── .gitignore
│
└── identity-service/
    ├── src/
    │   ├── main/
    │   │   ├── java/com/homeease/identity/
    │   │   │   ├── config/
    │   │   │   ├── controller/
    │   │   │   ├── dto/
    │   │   │   ├── entity/
    │   │   │   ├── enums/
    │   │   │   ├── exception/
    │   │   │   ├── repository/
    │   │   │   ├── security/
    │   │   │   └── service/
    │   │   │
    │   │   └── resources/
    │   └── test/
    └── pom.xml
```

## Getting Started

### Prerequisites
- JDK 21
- MySQL 8
- IntelliJ IDEA
- Git

### Database Setup

Create the database:

```sql
CREATE DATABASE homeease_identity;
```

### Environment Variables

Configure the following environment variables before starting the application:

```text
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
JWT_SECRET=your_base64_encoded_secret
```

### Run Identity Service

Navigate to the identity-service directory:

```bash
cd identity-service
```

Run using Maven:

```bash
mvn spring-boot:run
```

Or use the Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Application URL:

```text
http://localhost:8081
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/auth/register | Register a customer |
| POST | /api/v1/auth/login | Authenticate a user |
| GET | /api/v1/auth/me | Get authenticated user details |

## Future Enhancements

- API Gateway integration
- Additional microservices
- Inter-service communication using OpenFeign
- Kafka event-driven communication
- Redis caching
- Resilience4j fault tolerance
- Distributed transaction management
- Docker containerization
- CI/CD pipeline
- Centralized logging and monitoring
- React frontend

## Author

**Piyush Burde**

GitHub: https://github.com/PiyushBurde78
