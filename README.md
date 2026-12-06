# GravelHub 🚴

A full-stack gravel cycling platform for tour management, GPS data analysis and future route planning.

**Project status: In active development**

## About

GravelHub is a personal software engineering project combining my passion for gravel cycling with modern software development and architecture principles.

The goal is to build a maintainable and extensible platform that allows cyclists to manage, visualize, analyze and plan their gravel adventures.

## Technology Stack

### Backend

- Java 25 (Java 21 compilation target)
- Spring Boot
- Spring Data JPA
- Hibernate
- Jakarta Bean Validation
- Maven
- JUnit
- Mockito

### Frontend

- React
- TypeScript
- Vite
- CSS
- ESLint

### Infrastructure

- PostgreSQL 17
- Docker Compose
- Git and GitHub

## Implemented Features

### Tour Management

- RESTful API
- CRUD operations for cycling tours
- Persistent database storage
- Server-side filtering by minimum distance
- Input validation
- Global exception handling

### GPX Processing

- GPX file import
- GPS track point extraction
- Persistent track point storage
- Distance calculation using the Haversine formula
- Elevation gain and loss calculation
- Track point retrieval through the REST API

### Dashboard

- React-based dashboard
- Reusable UI components
- Tour overview
- Total distance
- Total number of tours
- Total elevation gain
- Total riding time
- Loading and error states

## Software Architecture

GravelHub follows a layered backend architecture combined with a component-based frontend.

```mermaid
flowchart TD
    A[React Frontend] --> B[REST API]
    B --> C[Controller Layer]
    C --> D[Service Layer]
    D --> E[Repository Layer]
    E --> F[(PostgreSQL)]
```

### Architectural Responsibilities

| Layer | Responsibility |
|---|---|
| Frontend | User interface and user interaction |
| Controller | HTTP requests and API responses |
| Service | Business logic and orchestration |
| Repository | Database access |
| Entity | Persistent domain data |
| DTO | Data transfer across application boundaries |
| Exception Handling | Centralized API error handling |

### Architectural Decisions

- **Separation of Concerns:** Presentation, business logic and persistence are separated to improve maintainability.
- **Dependency Injection:** Constructor-based dependency injection supports loose coupling and testability.
- **DTOs:** Dedicated data transfer objects support explicit input contracts.
- **Server-side Filtering:** Filtering is delegated to the backend and database to reduce unnecessary data transfer.
- **Externalized Configuration:** Database credentials are provided through environment variables rather than hardcoded into application code.
- **Component-based Frontend:** Reusable React components improve maintainability and consistency.
- **Centralized Error Handling:** API exceptions are handled consistently.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tours` | Get all tours |
| GET | `/api/tours/{id}` | Get a specific tour |
| POST | `/api/tours` | Create a tour |
| PUT | `/api/tours/{id}` | Update a tour |
| DELETE | `/api/tours/{id}` | Delete a tour |
| GET | `/api/tours/filter?minDistance=50` | Filter tours by minimum distance |
| GET | `/api/tours/{id}/track` | Retrieve GPS track points |

## Project Structure

```
gravelhub/
├── src/
│   ├── main/
│   │   ├── java/de/gravelhub/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── entity/
│   │   │   ├── dto/
│   │   │   └── exception/
│   │   └── resources/
│   └── test/
├── frontend/
│   └── src/
│       ├── api/
│       ├── components/
│       ├── types/
│       └── assets/
├── pom.xml
└── README.md
```

## Getting Started

### Requirements

- Java 25
- Node.js compatible with the project's Vite version
- npm
- Docker with Docker Compose

### Database Setup

Clone the repository and copy the environment configuration:

```bash
cp .env.example .env
```

Configure your database credentials in `.env`.

Start PostgreSQL:

```bash
docker compose up -d
```

### Start the Backend

From the project root:

```bash
set -a
source .env
set +a

./mvnw spring-boot:run
```

The REST API is available at:

http://localhost:8080/api/tours

### Start the Frontend

Open a separate terminal:

```bash
cd frontend
npm ci
npm run dev
```

The development frontend is typically available at:

http://localhost:5173

The Vite development proxy forwards API requests to the Spring Boot backend.

## Testing and Code Quality

The backend uses JUnit and Mockito to test individual application components and Spring Boot application initialization.

### Current Test Coverage

| Test Class | Tests |
|---|---:|
| TourControllerTest | 7 |
| TourServiceTest | 1 |
| TourStatisticsServiceTest | 1 |
| GravelhubApplicationTests | 1 |
| **Total** | **10** |

Latest local test result: **10 passed, 0 failures, 0 errors.**

### Run Backend Tests

Ensure PostgreSQL is running and the environment variables are loaded.

```bash
./mvnw clean test
```

### Frontend Quality Checks

```bash
cd frontend
npm run build
npm run lint
```

## Roadmap

### Completed

- [x] Spring Boot backend
- [x] REST API and CRUD
- [x] PostgreSQL integration
- [x] Docker Compose
- [x] Input validation
- [x] Global exception handling
- [x] GPX file import
- [x] GPS data analysis
- [x] Server-side distance filtering
- [x] React and TypeScript frontend
- [x] Dashboard and statistics
- [x] Initial automated backend testing

```markdown
## Dashboard Preview

![GravelHub Dashboard](docs/images/dashboard.png)
```


### Planned

- [ ] Frontend tour filtering
- [ ] Responsive dashboard
- [ ] Frontend tour management
- [ ] Frontend GPX upload
- [ ] Interactive maps with Leaflet
- [ ] Elevation profiles
- [ ] Route planning
- [ ] GPS tracking
- [ ] Database migrations with Flyway
- [ ] Integration testing with Testcontainers
- [ ] Architecture Decision Records (ADRs)
- [ ] CI/CD pipeline
- [ ] Deployment

## Engineering Goals

- Maintainability
- Testability
- Separation of concerns
- Extensibility
- Secure configuration management
- Reproducible development environments

## Motivation

GravelHub is part of my journey towards software and solution architecture.

Beyond implementing functional requirements, the project focuses on understanding architectural decisions, technology trade-offs, software quality and the design of maintainable software systems through a real-world use case.
