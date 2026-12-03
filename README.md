# GravelHub 🚴

A full-stack gravel cycling platform for route planning, activity tracking and GPS data analysis.

**Project status: In active development**

## About

GravelHub is a personal software development project combining my interest in gravel cycling with modern backend and frontend technologies.

The goal is to build a platform that allows cyclists to manage, plan, visualize and analyze their gravel adventures.

## Technology Stack

- Java 25
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Docker Compose
- Maven
- Jakarta Bean Validation

## Implemented Features

- RESTful API
- CRUD operations for cycling tours
- Persistent database storage
- Layered architecture
- Dependency injection
- Data Transfer Objects (DTOs)
- Input validation
- Basic HTTP error handling

## Architecture

Controller → Service → Repository → PostgreSQL

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/tours | Get all tours |
| GET | /api/tours/{id} | Get a specific tour |
| POST | /api/tours | Create a tour |
| PUT | /api/tours/{id} | Update a tour |
| DELETE | /api/tours/{id} | Delete a tour |

## Getting Started

Requirements: Java 25 and Docker Desktop.

1. Clone the repository.
2. Copy `.env.example` to `.env` and configure your database credentials.
3. Start PostgreSQL using `docker compose up -d`.
4. Load the environment variables using `set -a`, `source .env` and `set +a`.
5. Start the backend using `./mvnw spring-boot:run`.

The API is available at http://localhost:8080/api/tours.

## Roadmap

- [x] Spring Boot backend
- [x] REST API and CRUD
- [x] PostgreSQL integration
- [x] Docker Compose
- [x] Input validation
- [ ] Global exception handling
- [ ] GPX file import
- [ ] GPS data analysis
- [ ] React and TypeScript frontend
- [ ] Interactive maps with Leaflet
- [ ] Elevation profiles
- [ ] Route planning
- [ ] GPS tracking
- [ ] Automated testing
- [ ] CI/CD

## Motivation

This project is part of my journey to deepen my knowledge of Java, Spring Boot and full-stack software development while building an application around a real-world use case.
