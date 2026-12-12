# SmartKisan — SIH 2026

Phase 1 foundation for the farmer procurement queue platform.

## Implemented
- Spring Boot 4.1.1
- Java 21
- Spring MVC + Thymeleaf
- Spring Data JPA
- Spring Security
- MySQL
- Farmer registration/login
- Seed procurement centres and slots
- Slot booking
- Digital token generation
- Initial queue position
- Initial waiting-time estimate
- Farmer dashboard

## Setup
1. Install JDK 21+, Maven 3.9+, MySQL 8.4 LTS.
2. Create database:
   `CREATE DATABASE smartkisan CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`
3. Edit `src/main/resources/application.properties` and set the MySQL password.
4. Run `mvn spring-boot:run`.
5. Open http://localhost:8080

Seeded admin:
`admin@smartkisan.local`
`Admin@123`

The admin dashboard is not implemented yet; this credential is only seeded for the next phase.
