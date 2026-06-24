package com.adarsh.placementmanager.controller;

import com.adarsh.placementmanager.dto.AuthResponse;
import com.adarsh.placementmanager.dto.LoginRequest;
import com.adarsh.placementmanager.dto.RegisterRequest;
import com.adarsh.placementmanager.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) { //ResponseEntity lets us control all three status code, headers and body when sending response
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}