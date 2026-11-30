# Experiment 5: Derived Queries, Pagination and Sorting

## Aim
Search records without writing SQL, and return large result sets page by page and in sorted order.

## Part 1: Derived query methods
Added to `StudentRepository`:

| Method | Conceptual SQL |
|---|---|
| `findByName(String name)` | `SELECT * FROM students WHERE name = ?` |
| `findByNameContaining(String keyword)` | `SELECT * FROM students WHERE name LIKE '%?%'` |
| `findByEmail(String email)` | `SELECT * FROM students WHERE email = ?` |

Spring Data JPA parses the method name (`findBy` + property + keyword such as `Containing`, `StartingWith`, `IgnoreCase`, `Between`, `OrderBy`) and generates the query.

Endpoints:
- `GET /students/search/name/{name}`
- `GET /students/search/name/contains/{keyword}`
- `GET /students/search/email/{email}`

```
Client -> GET /students/search/name/Rahul -> HelloController
       -> studentRepository.findByName("Rahul") -> Spring Data JPA -> MySQL
```

## Part 2: Pagination
`GET /students/page?page=0&size=2` uses a `Pageable` parameter that Spring fills from the query string, and `findAll(pageable)` returns a `Page<Student>` containing the records plus metadata (`totalElements`, `totalPages`, `number`, `size`).

Sample data used for testing:
```bat
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":2,\"name\":\"Priya\",\"email\":\"priya@example.com\"}"
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":3,\"name\":\"Amit\",\"email\":\"amit@example.com\"}"
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":4,\"name\":\"Neha\",\"email\":\"neha@example.com\"}"
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":5,\"name\":\"Ravi\",\"email\":\"ravi@example.com\"}"
```
`page=0&size=2` and `page=1&size=2` return different pairs of students.

## Part 3: Sorting
`GET /students/sort/name` calls `findAll(Sort.by("name"))` and returns Amit, Neha, Priya, Rahul, Ravi.
(The paging endpoint can also sort: `/students/page?page=0&size=2&sort=name,desc`.)

## Key concepts
- Derived queries remove boilerplate SQL for common lookups.
- Pagination keeps responses small and fast as data grows.
- `Sort` and `Pageable` are passed straight to the repository; no SQL changes needed.
