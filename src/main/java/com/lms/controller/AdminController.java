package com.lms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import com.lms.model.Admin;
import com.lms.model.Role;
import com.lms.service.AdminService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Only an existing Admin can add another Admin
    @PostMapping("/save")
    public String save(@RequestBody Admin admin) {
        admin.setRole(Role.ADMIN); // Set role to ADMIN
        adminService.save(admin);
        return "Admin created successfully";
    }

    // Only Admin can see all admins
    @GetMapping("/getAll")
    public List<Admin> getAll(@RequestParam String role) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            throw new RuntimeException("Access denied: Only Admin can view admins.");
        }
        return adminService.getAllAdmin();
    }

    // Only Admin can delete an Admin
    @DeleteMapping("/delete/{id}")
    public String delete(@RequestParam String role, @PathVariable Long id) {
        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can delete admins.";
        }
        adminService.deleteAdmin(id);
        return "Admin deleted successfully";
    }

    // Admin can update any admin info
    @PutMapping("/update/{id}")
    public String update(
            @RequestParam String role,
            @PathVariable Long id,
            @RequestBody Admin updatedAdmin
    ) {
        Optional<Admin> existingOpt = adminService.getAdminById(id);

        if (existingOpt.isEmpty()) {
            return "Admin not found";
        }

        if (!role.equalsIgnoreCase("ADMIN")) {
            return "Access denied: Only Admin can update admins.";
        }

        Admin existing = existingOpt.get();

        // Preserve original role
        updatedAdmin.setRole(existing.getRole());

        adminService.update(id, updatedAdmin);
        return "Admin updated successfully";
    }

}
