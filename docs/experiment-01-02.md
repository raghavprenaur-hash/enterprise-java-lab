# Experiments 1 & 2: Setup and First REST Endpoints

## Aim
Install the toolchain (JDK, IntelliJ IDEA, Maven) and create a Spring Boot project with a first REST controller.

## What was done
1. Generated a Spring Boot project from Spring Initializr with:
   - Group: `com.example.ucs067`, Artifact: `student-management`
   - Dependencies: Spring Web MVC, Spring Boot DevTools
2. Changed the server port to `8081` in `application.properties`.
3. Created a `Student` model class with `id`, `name` and `email`.
4. Created `controller/HelloController.java` with three GET endpoints:

| Endpoint | Returns |
|---|---|
| `GET /hello` | `Hello, Spring Boot!` |
| `GET /student` | One hard-coded student as JSON |
| `GET /students` | A fixed list of three students |

## Key concepts
- `@SpringBootApplication` starts auto-configuration and component scanning.
- `@RestController` returns data (JSON) instead of a view.
- `@GetMapping` maps an HTTP GET path to a Java method.
- Jackson converts Java objects to JSON automatically using the getters.
