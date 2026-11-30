package com.example.ucs067.studentmanagement.controller;

import java.util.ArrayList;
import java.util.List;

import com.example.ucs067.studentmanagement.Student;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // In-memory storage: data lives only while the application is running
    private List<Student> students = new ArrayList<>(
            List.of(
                    new Student(1, "Rahul", "rahul@example.com"),
                    new Student(2, "Priya", "priya@example.com"),
                    new Student(3, "Amit", "amit@example.com")
            )
    );

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Rahul", "rahul@example.com");
    }

    // READ - all students
    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    // CREATE - add a new student
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    // READ - one student by ID
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // UPDATE - change name and email of an existing student
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setEmail(updatedStudent.getEmail());
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE - remove a student
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);
                return ResponseEntity.ok("Student deleted successfully");
            }
        }
        return ResponseEntity.notFound().build();
    }
}
