package com.adarsh.placementmanager.repository;

import com.adarsh.placementmanager.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentId(Long studentId);
    List<Application> findByJobPostingId(Long jobId);
    List<Application> findByStatus(Application.Status status);
    Optional<Application> findByStudentIdAndJobPostingId(Long studentId, Long jobId);
    Boolean existsByStudentIdAndJobPostingId(Long studentId, Long jobId);

    @Query("SELECT a FROM Application a WHERE a.jobPosting.company.id = :companyId AND a.status = :status")
    List<Application> findByCompanyIdAndStatus(Long companyId, Application.Status status);

    @Query("SELECT COUNT(a) FROM Application a WHERE a.jobPosting.id = :jobId AND a.status = 'SELECTED'")
    Long countSelectedByJob(Long jobId);
}