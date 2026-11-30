# Experiment 4: Database Connection, JPA Entity and Repository

## Aim
Replace the in-memory list with a real MySQL database using Spring Data JPA.

## Implementation steps
1. **MySQL**: verified with `mysql --version`, logged in with `mysql -u root -p` and ran:
   ```sql
   CREATE DATABASE studentdb;
   SHOW DATABASES;
   ```
2. **Dependencies** added to `pom.xml`: `spring-boot-starter-data-jpa` and `mysql-connector-j`.
3. **`application.properties`**: datasource URL, username, password, `ddl-auto=update`, `show-sql=true`.
   The password is read from the `DB_PASSWORD` environment variable so it never ends up on GitHub.
4. **`Student` became a JPA entity**: `@Entity`, `@Table(name = "students")`, and `@Id` on `id`.
   No `@GeneratedValue` yet, because the API still sends the id explicitly.
5. **`repository/StudentRepository`**: `interface StudentRepository extends JpaRepository<Student, Integer>`.
6. **Controller** now uses the repository instead of the `ArrayList` (constructor injection).

| Operation | Repository method |
|---|---|
| GET all | `findAll()` |
| POST | `save(student)` |
| GET by ID | `findById(id)` |
| PUT | `findById()` + `save()` |
| DELETE | `existsById()` + `deleteById()` |

## Verification
- Console shows the JDBC URL and `Hibernate: create table students (...)`.
- `curl -X POST ... {"id":1,"name":"Rahul",...}` then `GET /students` shows Rahul.
- Restarting the app keeps the data (it is now persistent).
- In MySQL: `USE studentdb; SELECT * FROM students;` shows the row.

## Key concepts
- **JPA / Hibernate** maps Java classes to tables (ORM).
- **`@Entity`** marks a persistent class; **`@Id`** marks the primary key.
- **Spring Data JPA** generates the repository implementation at runtime, so no SQL is written for basic CRUD.
- `ddl-auto=update` lets Hibernate create/alter the table to match the entity.
