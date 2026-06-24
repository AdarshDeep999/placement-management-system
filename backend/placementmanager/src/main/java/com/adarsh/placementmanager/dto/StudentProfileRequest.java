package com.adarsh.placementmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentProfileRequest {

    @NotBlank
    private String branch;

    @NotNull
    private Double cgpa;

    private Integer graduationYear;

    private String resumeUrl;

    private String[] skills;
}
