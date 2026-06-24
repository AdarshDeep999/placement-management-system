package com.adarsh.placementmanager.service;

import com.adarsh.placementmanager.dto.StudentProfileRequest;
import com.adarsh.placementmanager.dto.StudentProfileResponse;
import com.adarsh.placementmanager.entity.StudentProfile;
import com.adarsh.placementmanager.entity.User;
import com.adarsh.placementmanager.repository.StudentProfileRepository;
import com.adarsh.placementmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final UserRepository userRepository;

    public StudentProfileResponse createProfile(String email, StudentProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Prevent duplicate profile creation
        if (studentProfileRepository.findByUserId(user.getId()).isPresent()) {
            throw new RuntimeException("Profile already exists for this user");
        }

        StudentProfile profile = new StudentProfile();
        profile.setUser(user);
        profile.setBranch(request.getBranch());
        profile.setCgpa(request.getCgpa());
        profile.setGraduationYear(request.getGraduationYear());
        profile.setResumeUrl(request.getResumeUrl());
        profile.setSkills(request.getSkills());
        profile.setIsPlaced(false);

        StudentProfile saved = studentProfileRepository.save(profile);

        return mapToResponse(saved);
    }

    public StudentProfileResponse getMyProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        return mapToResponse(profile);
    }

    public StudentProfileResponse updateProfile(String email, StudentProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        StudentProfile profile = studentProfileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setBranch(request.getBranch());
        profile.setCgpa(request.getCgpa());
        profile.setGraduationYear(request.getGraduationYear());
        profile.setResumeUrl(request.getResumeUrl());
        profile.setSkills(request.getSkills());

        StudentProfile updated = studentProfileRepository.save(profile);

        return mapToResponse(updated);
    }

    private StudentProfileResponse mapToResponse(StudentProfile profile) {
        return new StudentProfileResponse(
                profile.getId(),
                profile.getUser().getName(),
                profile.getUser().getEmail(),
                profile.getBranch(),
                profile.getCgpa(),
                profile.getGraduationYear(),
                profile.getResumeUrl(),
                profile.getSkills(),
                profile.getIsPlaced()
        );
    }
}