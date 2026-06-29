# Portfolio Management API

A Spring Boot-based backend application designed for financial portfolio management. This API provides the foundational data model for tracking financial advisors, their clients, portfolios, and individual securities.

## Tech Stack

- **Java 17**
- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **H2 Database** (In-memory database for development and testing)
- **Maven**

## Domain Model

The application revolves around four core entities that model a basic financial management system:

1. **Advisor**: A financial professional who manages multiple clients.
2. **Client**: A customer who is assigned to an `Advisor` and owns a `Portfolio`.
3. **Portfolio**: A collection of investments owned by a `Client`.
4. **Security**: Individual investment assets (e.g., stocks, bonds) contained within a `Portfolio`.

### Relationships
- An **Advisor** can have many **Clients** (One-to-Many).
- A **Client** has exactly one **Portfolio** (One-to-One).
- A **Portfolio** can contain many **Securities** (One-to-Many).

## Getting Started

### Prerequisites

Ensure you have the following installed:
- [Java Development Kit (JDK) 17](https://jdk.java.net/17/)
- [Maven](https://maven.apache.org/install.html) (Optional, as you can use the IDE's built-in Maven)

### Running the Application

1. Clone the repository to your local machine.
2. Navigate to the project directory.
3. Use Maven to run the application:
   ```bash
   mvn spring-boot:run
   ```
4. The application will start and the in-memory H2 database will be initialized automatically.

## Project Structure

- `src/main/java/com/portfoliomanagement`: Main application source code.
  - `entities/`: Contains JPA entities defining the database schema.
  - `repositories/`: Contains Spring Data JPA interfaces for database operations.
- `src/main/resources`: Configuration files like `application.properties`.
- `src/test/`: Contains application test cases.
