package com.example.CRUDStudent.repository;

import com.example.CRUDStudent.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}