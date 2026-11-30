# Student Management REST API (Enterprise Java Lab, Experiments 1 to 9)

A Spring Boot REST API for managing students and their courses, built step by step across the Enterprise Java lab experiments. It starts as a "Hello, Spring Boot!" app and grows into a secured, validated, MySQL-backed CRUD service with automated tests.

All experiments live in **one project**. Each experiment is a separate Git commit, so you can see exactly what changed at every stage (on GitHub: the **Commits** link at the top of the file list).

```bash
git log --oneline                                  # one commit per experiment
git log --oneline --grep="Experiment 5"            # find the Experiment 5 commit id
git checkout <commit-id>                           # view the project as it was after that experiment
git checkout main                                  # back to the final version
git show <commit-id> --stat                        # list the files an experiment changed
```

## Tech stack

| Layer | Technology |
|---|---|
| Language | Java 17+ |
| Framework | Spring Boot 4 (Spring Web MVC) |
| Persistence | Spring Data JPA, Hibernate, MySQL 8 |
| Validation | Jakarta Bean Validation (`spring-boot-starter-validation`) |
| Security | Spring Security, HTTP Basic |
| Testing | JUnit 5, MockMvc, Spring Security Test, H2 (test only) |
| Build / IDE | Maven, IntelliJ IDEA |
| API testing | cURL (Windows CMD) |

## Project structure

```
student-management/
├── pom.xml
├── README.md
├── docs/
│   ├── experiment-01-02.md ... experiment-09.md   # write-up for each experiment
│   └── sql/exp8-auto-increment-fix.sql            # one-time DB correction (Exp 8)
├── scripts/
│   ├── exp8-curl-tests.bat                        # CRUD cURL tests
│   └── exp9-security-tests.bat                    # authentication cURL tests
└── src/
    ├── main/java/com/example/ucs067/studentmanagement/
    │   ├── StudentManagementApplication.java      # entry point
    │   ├── Student.java                           # JPA entity + validation
    │   ├── Course.java                            # JPA entity (many-to-one Student)
    │   ├── controller/HelloController.java        # REST endpoints
    │   ├── repository/StudentRepository.java      # JPA repo + derived queries
    │   ├── repository/CourseRepository.java
    │   ├── exception/GlobalExceptionHandler.java  # @RestControllerAdvice
    │   └── config/SecurityConfig.java             # SecurityFilterChain
    ├── main/resources/application.properties      # MySQL + security config
    └── test/
        ├── java/.../StudentManagementApplicationTests.java
        └── resources/application.properties       # H2 config for tests
```

## Experiments at a glance

| # | Topic | What was added | Write-up |
|---|---|---|---|
| 1-2 | Setup, first REST endpoints | Spring Boot project, port 8081, `/hello`, `/student`, `/students` | [docs](docs/experiment-01-02.md) |
| 3 | CRUD (in-memory) | `ArrayList` store, POST / GET by id / PUT / DELETE, 404 handling | [docs](docs/experiment-03.md) |
| 4 | Database + JPA | MySQL `studentdb`, `@Entity`, `StudentRepository extends JpaRepository` | [docs](docs/experiment-04.md) |
| 5 | Spring Data JPA queries | `findByName`, `findByNameContaining`, `findByEmail`, pagination, sorting | [docs](docs/experiment-05.md) |
| 6 | One-to-many relationship | `Course` entity, `@OneToMany` / `@ManyToOne`, JSON recursion fix | [docs](docs/experiment-06.md) |
| 7 | Validation + exception handling | `@NotBlank`, `@Email`, `@Valid`, `GlobalExceptionHandler` (400) | [docs](docs/experiment-07.md) |
| 8 | API testing | Auto-generated IDs, cURL test run, JUnit + MockMvc tests | [docs](docs/experiment-08.md) |
| 9 | Security | Spring Security, HTTP Basic, public `/hello`, protected everything else | [docs](docs/experiment-09.md) |

Experiments 10 and 11 (deployment with Docker) are outside the scope of this submission.

## API reference

All endpoints except `GET /hello` require HTTP Basic credentials (`admin` / `admin123`).

| Method | Endpoint | Description | Since |
|---|---|---|---|
| GET | `/hello` | Greeting (public) | Exp 1 |
| GET | `/student` | Sample student object | Exp 1 |
| GET | `/students` | All students | Exp 1 |
| POST | `/students` | Create a student (validated, id generated) | Exp 3 |
| GET | `/students/{id}` | One student, or 404 | Exp 3 |
| PUT | `/students/{id}` | Update name and email (validated), or 404 | Exp 3 |
| DELETE | `/students/{id}` | Delete a student and their courses, or 404 | Exp 3 |
| GET | `/students/search/name/{name}` | Exact name match | Exp 5 |
| GET | `/students/search/name/contains/{keyword}` | Name contains keyword | Exp 5 |
| GET | `/students/search/email/{email}` | Exact email match | Exp 5 |
| GET | `/students/page?page=0&size=2` | Paginated list (also `&sort=name,desc`) | Exp 5 |
| GET | `/students/sort/name` | All students sorted by name | Exp 5 |
| GET | `/courses` | All courses | Exp 6 |
| POST | `/students/{studentId}/courses` | Add a course to a student | Exp 6 |

Example student JSON:
```json
{
  "id": 1,
  "name": "Rahul",
  "email": "rahul@example.com",
  "courses": [
    { "id": 1, "courseName": "Enterprise Java", "credits": 4 }
  ]
}
```

## Running the application

### Prerequisites
- JDK 17 or newer
- Maven 3.9+ (or the Maven bundled with IntelliJ IDEA)
- MySQL 8.x running on `localhost:3306`

### 1. Create the database
```sql
mysql -u root -p
CREATE DATABASE studentdb;
```
Hibernate creates the `students` and `course` tables automatically (`ddl-auto=update`).

If you already had a `students` table from Experiments 4-7 (without auto-increment), run the one-time fix in [`docs/sql/exp8-auto-increment-fix.sql`](docs/sql/exp8-auto-increment-fix.sql).

### 2. Set your MySQL password
The password is **not** stored in the repository. Set it as an environment variable:

```bat
:: Windows CMD (current window only)
set DB_PASSWORD=your_mysql_password
```
```bash
# macOS / Linux
export DB_PASSWORD=your_mysql_password
```
In IntelliJ: *Run → Edit Configurations → Environment variables* → `DB_PASSWORD=your_mysql_password`.

(Optional: `DB_USERNAME`, default `root`.)

### 3. Start the app
- **IntelliJ:** open the folder, let Maven load, run `StudentManagementApplication`.
- **Command line:**
  ```bash
  mvn spring-boot:run
  ```
The API starts on **http://localhost:8081**.

### 4. Try it
```bat
curl -i http://localhost:8081/hello
curl -i -u admin:admin123 http://localhost:8081/students
curl -i -u admin:admin123 -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"name\":\"Rahul\",\"email\":\"rahul@example.com\"}"
curl -i -u admin:admin123 -X POST http://localhost:8081/students/1/courses -H "Content-Type: application/json" -d "{\"courseName\":\"Enterprise Java\",\"credits\":4}"
curl -i -u admin:admin123 http://localhost:8081/students/1
```
Or run the ready-made scripts: `scripts\exp8-curl-tests.bat` and `scripts\exp9-security-tests.bat`.

### 5. Run the automated tests
```bash
mvn test
```
Tests use an in-memory H2 database (configured in `src/test/resources/application.properties`), so they do **not** need MySQL running.

| Test | Checks |
|---|---|
| `contextLoads` | Application context starts |
| `helloEndpointReturnsMessage` | Public `/hello` returns 200 and the text |
| `invalidStudentDataReturnsBadRequest` | Blank name / bad email gives 400 with messages |
| `validStudentIsCreatedWithGeneratedId` | Valid POST returns a generated id |
| `unknownStudentReturnsNotFound` | Missing id gives 404 |
| `studentsWithoutCredentialsReturnsUnauthorized` | No credentials gives 401 |
| `studentsWithCorrectCredentialsReturnsOk` | `admin/admin123` gives 200 |
| `studentsWithWrongPasswordReturnsUnauthorized` | Wrong password gives 401 |
| `coursesWithoutCredentialsReturnsUnauthorized` | `/courses` is protected |

## How a request flows

```
Client (cURL / browser)
   │  HTTP + Basic auth header
   ▼
Spring Security filter chain   ── 401 if not authenticated (except GET /hello)
   ▼
HelloController (@RestController)
   │  @Valid @RequestBody  ── 400 via GlobalExceptionHandler if invalid
   ▼
StudentRepository / CourseRepository (Spring Data JPA)
   ▼
Hibernate  ──►  MySQL (studentdb: students, course)
```

## Key concepts

- **REST and HTTP:** resources (`/students`) manipulated with GET, POST, PUT, DELETE; status codes 200, 400, 401, 404 communicate the result.
- **Spring Boot auto-configuration:** adding a starter (web, JPA, validation, security) configures it with sensible defaults.
- **Controllers:** `@RestController`, `@GetMapping`/`@PostMapping`/…, `@PathVariable`, `@RequestBody`, `ResponseEntity`.
- **Dependency injection:** repositories are injected through the controller's constructor.
- **JPA/ORM:** `@Entity`, `@Table`, `@Id`, `@GeneratedValue(IDENTITY)` map Java objects to MySQL rows.
- **Spring Data repositories:** `JpaRepository` gives CRUD for free; derived query methods (`findByNameContaining`) generate SQL from method names; `Pageable` and `Sort` handle paging and ordering.
- **Relationships:** `@OneToMany(mappedBy)` on Student, `@ManyToOne` (owning side, holds `student_id`) on Course, cascade + orphan removal, `@JsonManagedReference`/`@JsonBackReference` to avoid infinite JSON.
- **Validation:** Bean Validation annotations on the entity, triggered by `@Valid`.
- **Centralized error handling:** `@RestControllerAdvice` + `@ExceptionHandler` turn exceptions into clean JSON responses.
- **Testing:** cURL for manual end-to-end checks; `@SpringBootTest` + MockMvc for automated tests; H2 isolates tests from the real database.
- **Security:** `SecurityFilterChain`, `permitAll()` vs `authenticated()`, HTTP Basic, why CSRF can be disabled for a stateless API but not for cookie-based web apps.

## Learning outcomes

After completing these experiments I can:
1. Create and run a Spring Boot project and expose REST endpoints.
2. Implement full CRUD and return correct HTTP status codes.
3. Connect a Spring Boot app to MySQL using Spring Data JPA without hand-written SQL.
4. Write derived query methods and add pagination and sorting to an API.
5. Model and persist a one-to-many relationship between entities.
6. Validate incoming data and handle errors in one central place.
7. Test REST APIs manually with cURL and automatically with JUnit and MockMvc.
8. Secure an API with Spring Security and HTTP Basic authentication.
9. Keep secrets (database password) out of version control and organise a project with clear Git history.

## Notes

- `admin` / `admin123` are classroom demo credentials only. A real deployment would store hashed passwords in a database and use HTTPS.
- `Page<Student>` is returned directly from `/students/page` as in the lab sheet; Spring Data may log a warning recommending a DTO for stable JSON.
