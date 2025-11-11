package com.lms.service;

import com.lms.model.Student;
import com.lms.model.Course;
import com.lms.repository.StudentRepository;
import com.lms.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Save or create new student, encode password, set default role if missing
    public Student save(Student student) {
        if (student.getRole() == null) {
            student.setRole(com.lms.model.Role.STUDENT);
        }
        if (student.getPassword() != null && !student.getPassword().isEmpty()) {
            student.setPassword(passwordEncoder.encode(student.getPassword()));
        }
        return studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    // Get student by ID, optional to check existence
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Enroll student to a course by adding to courses set
    public Student enrollCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourse().add(course);

        return studentRepository.save(student);
    }

    // Delete student by id
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Update student details
    public Student update(Long id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setUserName(updatedStudent.getUserName());
        existing.setEmail(updatedStudent.getEmail());
        // Only update password if provided (encoded)
        if (updatedStudent.getPassword() != null && !updatedStudent.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(updatedStudent.getPassword()));
        }
        // Role should be preserved or updated if needed
        if (updatedStudent.getRole() != null) {
            existing.setRole(updatedStudent.getRole());
        }
        // Courses can be updated if needed, but be careful here
        existing.setCourse(updatedStudent.getCourse());

        return studentRepository.save(existing);
    }
    
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        student.getCourse().add(course);
        studentRepository.save(student);
    }

}
