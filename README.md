# Aug26_Start

> Updated: 2026-08-18 — README improved and extended.

A simple Spring Boot REST API project that performs addition of two numbers and returns the result.

## Overview

This project is a beginner-friendly Spring Boot application built with Java 17 and Maven. It demonstrates a basic controller-service pattern and exposes a GET endpoint for calculation.

## Features

- Java 17 + Spring Boot
- REST API endpoint for addition
- Service layer separation
- Simple project structure for learning and expansion

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/example/demo/
│   │       ├── AppApplication.java
│   │       ├── MyController.java
│   │       ├── MyService.java
│   │       └── MyServiceImpl.java
└── test/
    └── java/
        └── com/example/demo/
            └── AppApplicationTests.java
```

## Prerequisites

Before running the project, make sure you have:

- Java 17 or newer
- Maven 3.9+ or use the included Maven wrapper

## Run the Application

### Windows

```bash
mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

Once the application is running, it will start on:

```text
http://localhost:8080
```

## API Endpoint

### Add two numbers

Request:

```http
GET /add?a=10&b=20
```

Response:

```text
30
```

## Example with curl

```bash
curl "http://localhost:8080/add?a=10&b=20"
```

Output:

```text
30
```

## Notes

- This app is intentionally simple and designed as a starting project for Spring Boot learning.
- You can extend it by adding validation, more endpoints, database support, or authentication.
- The default application port is `8080`.

## License

This project is currently provided as a learning/demo project without a specific license.
