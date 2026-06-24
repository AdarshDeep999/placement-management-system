package com.adarsh.placementmanager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "student_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne //one user has one studentProfile
    @JoinColumn(name = "user_id", nullable = false) //make new column user_id that stores fr
    private User user; //jpa understand object, so instead of just id, we store whole object, can access user from here too

    @Column(nullable = false)
    private String branch;

    @Column(nullable = false)
    private Double cgpa;

    @Column(name = "graduation_year")
    private Integer graduationYear;

    @Column(name = "resume_url")
    private String resumeUrl;

    @Column(columnDefinition = "text[]") //postgres has array support
    private String[] skills;

    @Column(name = "is_placed")
    private Boolean isPlaced = false;
}