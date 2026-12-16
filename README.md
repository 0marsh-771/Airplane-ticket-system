# ✈️ Airplane Ticket System

A microservices-based airplane ticket reservation system built with Java and Spring Boot. The project consists of two independent microservices that communicate with each other using OpenFeign and DTOs.

## 🏗️ Architecture

The system consists of two independent microservices:

### 1. MS-Tickets
Responsible for ticket-related operations and functionality.

### 2. MS-Users
Responsible for user-related operations and functionality.

### Service Communication

The microservices communicate through **OpenFeign Client**, exchanging data using DTOs.

Each microservice maintains its own entities and database structure. There are no direct JPA relationships between entities belonging to different microservices (such as `@OneToMany` or `@ManyToOne`).

This approach keeps the services independent and loosely coupled.

```text
       MS-Tickets
            |
            | OpenFeign
            | DTO Exchange
            |
            v
         MS-Users
```

## 🛠️ Technologies Used

- **Java** – Main programming language
- **Spring Boot** – Application framework
- **Spring Data JPA** – Database interaction
- **OpenFeign** – Inter-service communication
- **MapStruct** – DTO and entity mapping
- **Liquibase** – Database schema versioning and migrations
- **Lombok** – Boilerplate code reduction
- **Exception Handling** – Centralized exception handling

## ⚙️ Key Features & Implementation

- Microservices architecture with two independent services.
- Communication between services using OpenFeign.
- DTO-based data exchange between microservices.
- MapStruct for converting entities into DTOs and vice versa.
- Centralized exception handling.
- Database schema management using Liquibase.
- Lombok for cleaner and more maintainable code.
- Independent entity and database structures for each microservice.

## 📂 Project Structure

```text
airplane-ticket-system/
│
├── ms-tickets/
│   ├── src/
│   └── build.gradle
│
├── ms-users/
│   ├── src/
│   └── build.gradle
│
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java
- Gradle
- A compatible relational database

### Installation

1. Clone the repository:

```bash
git clone https://github.com/USERNAME/airplane-ticket-system.git
```

2. Navigate to the project directory:

```bash
cd airplane-ticket-system
```

3. Configure the database connection and service URLs in the application configuration files of both microservices.

4. Run each microservice independently using Gradle or IntelliJ IDEA.

## 🎯 Project Purpose

This project was developed to practice backend development with Spring Boot and explore microservices architecture.

The main focus was on service separation, inter-service communication, DTO-based data exchange, database migration management, and clean code organization.
