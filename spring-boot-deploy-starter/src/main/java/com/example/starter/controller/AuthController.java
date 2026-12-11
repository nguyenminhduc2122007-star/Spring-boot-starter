package com.example.starter.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login() {
        // Basic auth stub - security configuration not implemented yet
        return ResponseEntity.ok(Map.of("message", "Login endpoint stub"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout() {
        // Logout stub - session/token management not implemented yet
        return ResponseEntity.ok(Map.of("message", "Logout endpoint stub"));
    }
}
