package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.lms.model.Course;
import com.lms.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Only Admin or Instructor can create a Course
    @PostMapping("/save")
    public String save(@RequestBody Course course, @RequestParam String role) {
        if (!role.equalsIgnoreCase("ADMIN") && !role.equalsIgnoreCase("INSTRUCTOR")) {
            return "Access denied: Only Admin or Instructor can create courses.";
        }
        courseService.save(course);
        return "Course created successfully";
    }

    // Anyone can view all courses
    @GetMapping("/getAll")
    public List<Course> getAll() {
        return courseService.getAllCourse();
    }

    // Only Admin or Instructor can delete a Course
    @DeleteMapping("/delete/{id}")
    public String delete(@RequestParam String role, @PathVariable Long id) {
        if (!role.equalsIgnoreCase("ADMIN") && !role.equalsIgnoreCase("INSTRUCTOR")) {
            return "Access denied: Only Admin or Instructor can delete courses.";
        }
        courseService.delete(id);
        return "Course deleted successfully";
    }

    // Only Admin or Instructor can update a Course
    @PutMapping("/update/{id}")
    public String update(
            @RequestParam String role,
            @PathVariable Long id,
            @RequestBody Course updatedCourse
    ) {
        Optional<Course> existingOpt = courseService.getCourseById(id);

        if (existingOpt.isEmpty()) {
            return "Course not found";
        }

        if (!role.equalsIgnoreCase("ADMIN") && !role.equalsIgnoreCase("INSTRUCTOR")) {
            return "Access denied: Only Admin or Instructor can update courses.";
        }

        courseService.update(id, updatedCourse);
        return "Course updated successfully";
    }
}
