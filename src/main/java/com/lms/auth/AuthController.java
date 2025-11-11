package com.lms.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lms.model.Role;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody AuthRequest request) {
        String username = request.getUserName();
        String password = request.getPassword();
        String roleStr = request.getRole();

        // Basic validation
        if (username == null || password == null || roleStr == null) {
            return ResponseEntity.badRequest().body("Username, password, and role are required.");
        }

        // Parse role safely
        Role role;
        try {
            role = Role.valueOf(roleStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Invalid role: " + roleStr);
        }

        // Delegate login check to service
        boolean loginSuccess = authService.login(username, password, role);

        if (loginSuccess) {
            return ResponseEntity.ok(role + " login success");
        } else {
            return ResponseEntity.status(401).body("Invalid username/password");
        }
    }
}
