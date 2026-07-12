package org.example.hospitalmanagementsystem.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Services.AuthService;
import org.example.hospitalmanagementsystem.dto.LoginRequest;
import org.example.hospitalmanagementsystem.dto.LoginResponse;
import org.example.hospitalmanagementsystem.dto.RegisterRequest;
import org.example.hospitalmanagementsystem.dto.RegisterResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public RegisterResponse register(@RequestBody @Valid RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }
}
