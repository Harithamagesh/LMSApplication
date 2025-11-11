package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.lms.model.Instructor;
import com.lms.model.Role;
import com.lms.service.InstructorService;

@RestController
@RequestMapping("/instructor")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    // Only Admin can add instructors
    @PostMapping("/save")
    public String save(@RequestParam String role, @RequestBody Instructor instructor) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can add instructors.";
        }
        instructor.setRole(Role.INSTRUCTOR);
        instructorService.save(instructor);
        return "Instructor saved successfully";
    }

    // Only Admin can view all instructors
    @GetMapping("/getAll")
    public List<Instructor> getAll(@RequestParam String role) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new RuntimeException("Access denied: Only Admin can view instructors.");
        }
        return instructorService.getAll();
    }

    // Only Admin can delete an instructor
    @DeleteMapping("/delete/{id}")
    public String delete(@RequestParam String role, @PathVariable Long id) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can delete instructors.";
        }
        instructorService.delete(id);
        return "Instructor deleted successfully";
    }

    // Admin can update anyone; Instructor can update only themselves
    @PutMapping("/update/{id}")
    public String update(
            @RequestParam String username,
            @RequestParam String role,
            @PathVariable Long id,
            @RequestBody Instructor updatedInstructor
    ) {
        Optional<Instructor> existingOpt = instructorService.getById(id);

        if (existingOpt.isEmpty()) {
            return "Instructor not found";
        }

        Instructor existing = existingOpt.get();

        // Admin can update anyone, Instructor can update only themselves
        if (role.equalsIgnoreCase("ADMIN") ||
                (role.equalsIgnoreCase("INSTRUCTOR") && existing.getUserName().equals(username))) {

            // Preserve original role
            updatedInstructor.setRole(existing.getRole());

            instructorService.update(id, updatedInstructor);
            return "Instructor updated successfully";
        }

        return "Access denied: Not authorized to update this instructor.";
    }

}
