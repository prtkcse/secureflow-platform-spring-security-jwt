
# SecureFlow – Enterprise Identity & Access Management Platform

SecureFlow is a Spring Boot-based microservices application
designed to demonstrate enterprise authentication,
authorization, and identity management.

## Technology Stack

- Java 21
- Spring Boot 4.2
- Spring Security
- JWT Authentication
- Spring Cloud Gateway
- Netflix Eureka
- MySQL
- Spring Data JPA
- Flyway
- Google Jib
- Spring Boot Actuator
- SLF4J / Logback
- Swagger / OpenAPI

## Architecture

The platform consists of:

- API Gateway
- Authentication Service
- Employee Service
- Access Management Service
- Audit Service
- Eureka Discovery Server

## Key Features

- Stateless JWT authentication
- Role-based access control
- Fine-grained permissions
- Secure refresh token lifecycle
- Employee management
- Application access approval workflows
- Security audit logging

## Current Development Status

- [x] Phase 1: Project Foundation
- [ ] Phase 2: Authentication Service
- [ ] Phase 3: Advanced JWT Security
- [ ] Phase 4: Employee Service
- [ ] Phase 5: Access Management Service
- [ ] Phase 6: Audit Service
- [ ] Phase 7: Integration and Testing
- [ ] Phase 8: Portfolio Readiness

## Local Development

Requirements:
- Java 21
- Maven 3.9+
- MySQL 8+
- Docker Desktop (for Jib image builds)

All services are designed to run locally.
