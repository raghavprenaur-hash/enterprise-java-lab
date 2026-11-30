package com.example.ucs067.studentmanagement.repository;

import com.example.ucs067.studentmanagement.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Student -> the entity this repository manages
// Integer -> the type of the entity's primary key (id)
public interface StudentRepository
        extends JpaRepository<Student, Integer> {

    // Derived query methods: Spring Data JPA builds the SQL from the method name

    // SELECT * FROM students WHERE name = ?
    List<Student> findByName(String name);

    // SELECT * FROM students WHERE name LIKE %?%
    List<Student> findByNameContaining(String keyword);

    // SELECT * FROM students WHERE email = ?
    List<Student> findByEmail(String email);
}
