package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.lms.model.Student;
import com.lms.model.Role;
import com.lms.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Only Admin can add a Student
    @PostMapping("/save")
    public String save(@RequestBody Student student, @RequestParam String role) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can create students.";
        }
        student.setRole(Role.STUDENT); // Force role to STUDENT
        studentService.save(student);
        return "Student created successfully";
    }

    // Only Admin can see all students
    @GetMapping("/getAll")
    public List<Student> getAll(@RequestParam String role) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new RuntimeException("Access denied: Only Admin can view students.");
        }
        return studentService.getAllStudent();
    }

    // Only Admin can delete a Student
    @DeleteMapping("/delete/{id}")
    public String delete(@RequestParam String role, @PathVariable Long id) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can delete students.";
        }
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }

    // Only Admin can update a Student
    @PutMapping("/update/{id}")
    public String update(
            @RequestParam String role,
            @PathVariable Long id,
            @RequestBody Student updatedStudent
    ) {
        Optional<Student> existingOpt = studentService.getStudentById(id);

        if (existingOpt.isEmpty()) {
            return "Student not found";
        }

        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can update students.";
        }

        Student existing = existingOpt.get();
        updatedStudent.setRole(existing.getRole()); // Preserve role

        studentService.update(id, updatedStudent);
        return "Student updated successfully";
    }
    
    @PostMapping("/{studentId}/course/{courseId}")
    public String enrollStudentInCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        studentService.enrollStudentInCourse(studentId, courseId);
        return "Student " + studentId + " enrolled in course " + courseId;
    }

}
