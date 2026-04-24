# demo — Java 7 Spring Boot sample app

Minimal Spring Boot 1.5.22 app compiled to Java 7, intended as test input for
the JDK 17 Updater migration workflow.

## Structure
```
src/main/java/com/example/demo/
├── DemoApplication.java
├── config/SwaggerConfig.java
├── controller/GreetingController.java
├── dao/GreetingDao.java          (dummy DAO — canned values)
├── model/Message.java
├── service/GreetingService.java
└── util/StringUtils.java
```

## Endpoints
| Method | Path                    | Purpose                           |
|--------|-------------------------|-----------------------------------|
| GET    | `/api/greet/{name}`     | Returns `Hello, {name}`           |
| GET    | `/api/farewell/{name}`  | Returns `Goodbye, {name}`         |
| POST   | `/api/transform`        | Reverses + uppercases `input`     |

## Run
```
mvn spring-boot:run
```
Swagger UI: http://localhost:8080/swagger-ui.html
Static spec: `swagger.json` at repo root (matches the API contract).

## Build
```
mvn clean install
```
