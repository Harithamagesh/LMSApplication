package com.lms.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.lms.model.*;
import com.lms.repository.*;

@Service
public class AuthService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private InstructorRepository instructorRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean login(String username, String password, Role role) {
        switch (role) {
            case ADMIN:
                Admin admin = adminRepo.findByUserName(username);
                return admin != null && passwordEncoder.matches(password, admin.getPassword());

            case INSTRUCTOR:
                Instructor inst = instructorRepo.findByUserName(username);
                return inst != null && passwordEncoder.matches(password, inst.getPassword());

            case STUDENT:
                Student stu = studentRepo.findByUserName(username);
                return stu != null && passwordEncoder.matches(password, stu.getPassword());

            default:
                return false;
        }
    }
}
