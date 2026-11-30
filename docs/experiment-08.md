# Experiment 8: REST API Testing with cURL and Automated Tests

## Aim
Test the CRUD API end to end with cURL, check HTTP status codes, and add automated tests with JUnit 5 and MockMvc.

## HTTP methods and status codes
| Method | Purpose | CRUD |
|---|---|---|
| GET | Retrieve data | Read |
| POST | Create a record | Create |
| PUT | Update a record | Update |
| DELETE | Delete a record | Delete |

| Code | Meaning |
|---|---|
| 200 | OK |
| 201 | Created |
| 400 | Bad Request (validation failure) |
| 404 | Not Found |
| 500 | Internal Server Error |

## Implementation steps
1. **Database correction (one time)**: `students.id` was not `AUTO_INCREMENT`. The fix (drop FK, modify column, restore FK) is in [`sql/exp8-auto-increment-fix.sql`](sql/exp8-auto-increment-fix.sql).
2. **`Student.java`**:
   - `@Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;`
   - removed `@Positive` (the client no longer sends an id)
   - constructor changed to `Student(String name, String email)`; getter/setter now use `Integer`
   - `@NotBlank` / `@Email` messages kept from Experiment 7
3. **Controller**: `/student` now uses `new Student("Rahul", "rahul@example.com")`.
4. **`StudentManagementApplicationTests`** (`@SpringBootTest` + `@AutoConfigureMockMvc`):
   - `contextLoads`
   - `helloEndpointReturnsMessage` – 200 and the greeting
   - `invalidStudentDataReturnsBadRequest` – 400 with both validation messages
   - `validStudentIsCreatedWithGeneratedId` – 200 and a numeric generated id (extra)
   - `unknownStudentReturnsNotFound` – 404 (extra)
5. **Test database**: `src/test/resources/application.properties` points the tests at an in-memory **H2** database (MySQL mode), so `mvn test` runs on any machine without MySQL or a password. The real app still uses MySQL.

## cURL testing
All eight steps are in [`scripts/exp8-curl-tests.bat`](../scripts/exp8-curl-tests.bat):
GET all → GET by id → POST (generated id, e.g. 11) → GET → PUT → GET → DELETE → GET (expect `HTTP/1.1 404`).

## Running the automated tests
```bash
mvn test
```

## Key concepts
- cURL sends raw HTTP requests; `-i` shows the status line and headers.
- `GenerationType.IDENTITY` lets the database assign primary keys.
- MockMvc tests the web layer without starting a real server.
- Using a wrapper type (`Integer`) lets `id` be `null` before the record is saved.
