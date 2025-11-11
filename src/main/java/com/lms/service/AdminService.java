package com.lms.service;

import com.lms.model.Admin;
import com.lms.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public Admin save(Admin admin) {
        if (admin.getPassword() != null && !admin.getPassword().isEmpty()) {
            admin.setPassword(passwordEncoder.encode(admin.getPassword()));
        } else {
            if (admin.getAdminId() != null) {
                Admin existingAdmin = adminRepository.findById(admin.getAdminId()).orElse(null);
                if (existingAdmin != null) {
                    admin.setPassword(existingAdmin.getPassword());
                }
            }
        }
        return adminRepository.save(admin);
    }

    public List<Admin> getAllAdmin() {
        return adminRepository.findAll();
    }

    public Optional<Admin> getAdminById(Long id) {
        return adminRepository.findById(id);
    }

    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }

    public Admin update(Long id, Admin updatedAdmin) {
        updatedAdmin.setAdminId(id);
        return save(updatedAdmin); // Uses save logic for password handling
    }
}
