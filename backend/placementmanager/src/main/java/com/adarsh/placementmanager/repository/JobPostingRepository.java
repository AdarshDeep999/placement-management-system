package com.adarsh.placementmanager.repository;

import com.adarsh.placementmanager.entity.JobPosting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobPostingRepository extends JpaRepository<JobPosting, Long> {
    List<JobPosting> findByIsActive(Boolean isActive);
    List<JobPosting> findByCompanyId(Long companyId);
    List<JobPosting> findByMinCgpaLessThanEqual(Double cgpa);

    @Query("SELECT j FROM JobPosting j WHERE j.isActive = true AND j.minCgpa <= :cgpa")
    List<JobPosting> findEligibleJobs(Double cgpa);

    @Query("SELECT j FROM JobPosting j WHERE j.isActive = true AND j.minCgpa <= :cgpa AND j.company.sector = :sector")
    List<JobPosting> findEligibleJobsBySector(Double cgpa, String sector);
}