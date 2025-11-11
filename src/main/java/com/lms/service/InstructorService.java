package com.lms.service;

import com.lms.model.Instructor;
import com.lms.model.Role;
import com.lms.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Create new instructor
    public Instructor save(Instructor instructor) {
        instructor.setPassword(passwordEncoder.encode(instructor.getPassword()));
        instructor.setRole(Role.INSTRUCTOR);
        return instructorRepository.save(instructor);
    }

    // Get all instructors
    public List<Instructor> getAll() {
        return instructorRepository.findAll();
    }

    // Get instructor by ID
    public Optional<Instructor> getById(Long id) {
        return instructorRepository.findById(id);
    }

    // Update instructor details
    public Instructor update(Long id, Instructor updatedInstructor) {
        return instructorRepository.findById(id).map(existing -> {
            existing.setUserName(updatedInstructor.getUserName());
            existing.setEmail(updatedInstructor.getEmail());

            // Encode password before saving
            existing.setPassword(passwordEncoder.encode(updatedInstructor.getPassword()));

            // Force role to INSTRUCTOR
            existing.setRole(Role.INSTRUCTOR);

            return instructorRepository.save(existing);
        }).orElse(null);
    }

    // Delete instructor by ID
    public void delete(Long id) {
        instructorRepository.deleteById(id);
    }
}
