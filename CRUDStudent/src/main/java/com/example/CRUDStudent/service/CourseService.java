package com.example.CRUDStudent.service;

import com.example.CRUDStudent.entity.Course;
import com.example.CRUDStudent.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Add Course
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get Course By ID
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with ID : " + id));
    }

    // Update Course
    public Course updateCourse(Long id, Course course) {

        Course existingCourse = getCourseById(id);

        existingCourse.setCourseName(course.getCourseName());
        existingCourse.setDuration(course.getDuration());

        return courseRepository.save(existingCourse);
    }

    // Delete Course
    public String deleteCourse(Long id) {

        Course course = getCourseById(id);

        courseRepository.delete(course);

        return "Course deleted successfully.";
    }
}