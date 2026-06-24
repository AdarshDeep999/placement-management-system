package com.adarsh.placementmanager.controller;

import com.adarsh.placementmanager.dto.StudentProfileRequest;
import com.adarsh.placementmanager.dto.StudentProfileResponse;
import com.adarsh.placementmanager.service.StudentProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @PostMapping("/profile")
    public ResponseEntity<StudentProfileResponse> createProfile(
            @Valid @RequestBody StudentProfileRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        StudentProfileResponse response = studentProfileService.createProfile(email, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/profile")
    public ResponseEntity<StudentProfileResponse> getMyProfile(Authentication authentication) {
        String email = authentication.getName();
        StudentProfileResponse response = studentProfileService.getMyProfile(email);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/profile")
    public ResponseEntity<StudentProfileResponse> updateProfile(
            @Valid @RequestBody StudentProfileRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        StudentProfileResponse response = studentProfileService.updateProfile(email, request);
        return ResponseEntity.ok(response);
    }
}