package com.adarsh.placementmanager.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false) //fr defined so joinColumn
    private User user;

    @Column(name = "company_name", nullable = false) //declared column name as object is is different
    private String companyName;

    @Column
    private String sector;

    @Column
    private String website;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL) //it doesnt contain the fr of this relationship, its the other end, so its saying, i dont own this relationship, go check there, it has company column
    private List<JobPosting> jobPostings;
}