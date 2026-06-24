package com.adarsh.placementmanager.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfileResponse {
    private Long id;
    private String name;        // from User entity
    private String email;       // from User entity
    private String branch;
    private Double cgpa;
    private Integer graduationYear;
    private String resumeUrl;
    private String[] skills;
    private Boolean isPlaced;
}