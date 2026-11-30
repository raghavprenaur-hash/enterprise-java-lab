# Experiment 3: CRUD REST API (In-Memory)

## Aim
Implement Create, Read, Update and Delete operations for students using an in-memory `ArrayList`.

## Implementation steps
1. **Updated `Student.java`**: added a default (no-arg) constructor and setter methods.

   | Addition | Purpose |
   |---|---|
   | Default constructor | Lets Spring Boot (Jackson) create a `Student` object from JSON |
   | Setter methods | Let Jackson assign JSON values to the object's fields |
   | Existing parameterized constructor | Lets us create students manually in code |

2. **In-memory list** in `HelloController`: `List<Student> students = new ArrayList<>(List.of(...))` seeded with Rahul, Priya and Amit. `List.of` alone is immutable, so it is wrapped in an `ArrayList` to allow add/remove.
3. **Endpoints added**

   | Method | Path | Annotation(s) | Result |
   |---|---|---|---|
   | GET | `/students` | `@GetMapping` | All students |
   | POST | `/students` | `@PostMapping`, `@RequestBody` | Adds a student |
   | GET | `/students/{id}` | `@PathVariable`, `ResponseEntity` | One student or 404 |
   | PUT | `/students/{id}` | `@PutMapping` | Updates name/email or 404 |
   | DELETE | `/students/{id}` | `@DeleteMapping` | "Student deleted successfully" or 404 |

## Testing (Windows CMD)
```bat
curl -X POST http://localhost:8081/students -H "Content-Type: application/json" -d "{\"id\":4,\"name\":\"Neha\",\"email\":\"neha@example.com\"}"
curl http://localhost:8081/students/4
curl -X PUT http://localhost:8081/students/2 -H "Content-Type: application/json" -d "{\"id\":2,\"name\":\"Priya Sharma\",\"email\":\"priya.sharma@example.com\"}"
curl -X DELETE http://localhost:8081/students/3
curl -i http://localhost:8081/students/3     :: expect HTTP 404
```

## Key concepts
- `@RequestBody` turns incoming JSON into a Java object.
- `@PathVariable` reads a value from the URL (e.g. the `{id}`).
- `ResponseEntity` lets us choose the HTTP status (`200 OK` vs `404 Not Found`).
- Data is lost when the app restarts, which is why Experiment 4 adds a database.
