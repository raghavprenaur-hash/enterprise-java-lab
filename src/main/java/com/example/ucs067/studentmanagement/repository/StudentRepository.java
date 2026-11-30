package com.example.ucs067.studentmanagement.repository;

import com.example.ucs067.studentmanagement.Student;
import org.springframework.data.jpa.repository.JpaRepository;

// Student -> the entity this repository manages
// Integer -> the type of the entity's primary key (id)
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
