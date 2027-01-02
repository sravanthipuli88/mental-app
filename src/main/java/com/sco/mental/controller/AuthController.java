package com.sco.mental.controller;

import com.sco.mental.dto.AuthResponse;
import com.sco.mental.dto.LoginRequest;
import com.sco.mental.dto.RegisterRequest;
import com.sco.mental.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }
     @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long userId) {

    	authService.deleteUserById(userId);

        return ResponseEntity.ok(
                "User deleted successfully. User ID: " + userId);
    }
}
