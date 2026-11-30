# Experiment 6: One-to-Many Relationship (Student – Course)

## Aim
Model "one student can take many courses" with JPA relationships.

```
One Student ──────> Many Courses
   Rahul             Enterprise Java, Database Management Systems, ...
```

## Implementation steps
1. **`Course.java`** entity: `id` (`@GeneratedValue IDENTITY`), `courseName`, `credits`.
2. **`Student.java`**: added
   ```java
   @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
   @JsonManagedReference
   private List<Course> courses = new ArrayList<>();
   ```
   plus `getCourses()` / `setCourses()`.
3. **`Course.java`**: added the owning side
   ```java
   @ManyToOne
   @JsonBackReference
   private Student student;
   ```
4. **`CourseRepository extends JpaRepository<Course, Integer>`**.
5. **Controller**: injected `CourseRepository`, added `GET /courses` and `POST /students/{studentId}/courses`.

Resulting table:
```
course
id | course_name                 | credits | student_id
1  | Enterprise Java             | 4       | 1
2  | Database Management Systems | 3       | 1
```

## Testing
```bat
curl -X POST http://localhost:8081/students/1/courses -H "Content-Type: application/json" -d "{\"courseName\":\"Enterprise Java\",\"credits\":4}"
curl -X POST http://localhost:8081/students/1/courses -H "Content-Type: application/json" -d "{\"courseName\":\"Database Management Systems\",\"credits\":3}"
```
`GET /students/1` now shows Rahul with both courses, and they survive a restart.

## Key concepts
- `@OneToMany` describes the relationship from the Student side; `@ManyToOne` on Course is the **owning side** that stores the foreign key `student_id`.
- `mappedBy` tells JPA not to create a second join table.
- `cascade = ALL` + `orphanRemoval = true`: deleting a student deletes their courses.
- Bidirectional relationships cause infinite JSON recursion; `@JsonManagedReference` (serialized) and `@JsonBackReference` (skipped) fix it.
