package com.example.CRUDStudent.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.CRUDStudent.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
