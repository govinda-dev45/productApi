package com.zest.productapi.controller;

import org.springframework.web.bind.annotation.*;

import com.zest.productapi.dto.AuthRequest;
import com.zest.productapi.dto.AuthResponse;
import com.zest.productapi.service.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}
