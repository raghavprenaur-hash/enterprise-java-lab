# Experiment 7: Input Validation and Centralized Exception Handling

## Aim
Reject invalid student data (blank name, bad email) and return clear `400 Bad Request` messages instead of stack traces.

## Implementation steps
1. **Dependency**: `spring-boot-starter-validation` (Jakarta Bean Validation / Hibernate Validator).
2. **`Student.java`** field rules:
   ```java
   @Id
   @Positive(message = "Student ID must be a positive number")
   private int id;

   @NotBlank(message = "Student name is required")
   private String name;

   @NotBlank(message = "Student email is required")
   @Email(message = "Please provide a valid email address")
   private String email;
   ```
3. **`HelloController`**: `@Valid @RequestBody` on the POST and PUT student endpoints so the rules actually run.
4. **`exception/GlobalExceptionHandler.java`** with `@RestControllerAdvice` and
   `@ExceptionHandler(MethodArgumentNotValidException.class)` that returns a map of `field -> message` with HTTP 400.

## Testing
```bat
:: invalid POST -> 400
curl -i -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":10,\"name\":\"\",\"email\":\"not-an-email\"}"
:: valid POST -> 200
curl -i -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":10,\"name\":\"Neha Sharma\",\"email\":\"neha@example.com\"}"
:: invalid PUT -> 400
curl -i -X PUT http://localhost:8081/students/10 -H "Content-Type: application/json" -d "{\"id\":10,\"name\":\"\",\"email\":\"invalid-email\"}"
:: record unchanged
curl http://localhost:8081/students/10
```
Example 400 body:
```json
{
  "name": "Student name is required",
  "email": "Please provide a valid email address"
}
```

## Key concepts
- `@NotBlank` rejects null, empty and whitespace-only text; `@Email` checks format; `@Positive` requires > 0.
- `@Valid` triggers validation before the method body runs, so invalid data never reaches the database.
- `@RestControllerAdvice` keeps error handling in one place instead of every controller.
- Data integrity: a failed PUT leaves the existing record untouched.
