package com.example.CRUDStudent.service;

import com.example.CRUDStudent.entity.Course;
import com.example.CRUDStudent.entity.Student;
import com.example.CRUDStudent.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Add Student
    public Student saveStudent(Student student) {

        // Set the student reference in each course
        if (student.getCourses() != null) {
            for (Course course : student.getCourses()) {
                course.setStudent(student);
            }
        }

        return studentRepository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID : " + id));
    }

    // Update Student
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());

        existingStudent.getCourses().clear();

        if (student.getCourses() != null) {
            for (Course course : student.getCourses()) {
                course.setStudent(existingStudent);
                existingStudent.getCourses().add(course);
            }
        }

        return studentRepository.save(existingStudent);
    }

    // Delete Student
    public String deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);

        return "Student deleted successfully.";
    }
}