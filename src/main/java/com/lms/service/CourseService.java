package com.lms.service;

import com.lms.model.Course;
import com.lms.model.Instructor;
import com.lms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Save a course
    public Course save(Course course) {
        return courseRepository.save(course);
    }

    // Get all courses
    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

    // Get course by ID
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // Update course details
    public Course update(Long id, Course updatedCourse) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setCourseLink(updatedCourse.getCourseLink());
        existingCourse.setDuration(updatedCourse.getDuration());
        existingCourse.setLevel(updatedCourse.getLevel());

        if (updatedCourse.getInstructor() != null) {
            existingCourse.setInstructor(updatedCourse.getInstructor());
        }

        return courseRepository.save(existingCourse);
    }

    // Delete course by id
    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found");
        }
        courseRepository.deleteById(id);
    }

    // Get courses by instructor
    public List<Course> getCoursesByInstructor(Instructor instructor) {
        return courseRepository.findByInstructor(instructor);
    }
}
