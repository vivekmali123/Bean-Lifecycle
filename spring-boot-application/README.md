# Spring Boot Application

A new Spring Boot application project.

## Project Structure

```
spring-boot-application/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mbi/springboot/
│   │   │       ├── SpringBootApplicationMain.java
│   │   │       └── controller/
│   │   │           └── HelloController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/mbi/springboot/
│               └── SpringBootApplicationMainTest.java
└── pom.xml
```

## Prerequisites

- Java 17 or higher
- Maven 3.6.0 or higher

## Getting Started

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Hello Endpoint (No Parameter)
```
GET http://localhost:8080/api/hello
Response: Hello from Spring Boot Application!
```

### Hello Endpoint (With Parameter)
```
GET http://localhost:8080/api/hello/{name}
Response: Hello, {name}!
```

### H2 Database Console
```
http://localhost:8080/h2-console
```

## Dependencies

- **Spring Boot Web Starter** - For building REST APIs
- **Spring Boot Data JPA** - For database operations
- **H2 Database** - Embedded database
- **Lombok** - To reduce boilerplate code
- **Spring Boot DevTools** - For faster development cycle
- **Spring Boot Test** - For testing

## Configuration

Edit `src/main/resources/application.properties` to customize:
- Server port
- Database settings
- JPA/Hibernate settings
- Logging configuration

## Running Tests

```bash
mvn test
```

## Building for Production

```bash
mvn clean package
java -jar target/spring-boot-application-1.0.0.jar
```

## Notes

- The application uses an embedded H2 database by default
- Hibernate DDL is set to `update`, which means it will create/update tables automatically
- DevTools is included for faster development with automatic restart
