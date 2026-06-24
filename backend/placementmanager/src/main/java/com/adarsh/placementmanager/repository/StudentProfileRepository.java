package com.adarsh.placementmanager.repository;

import com.adarsh.placementmanager.entity.StudentProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfile, Long> {
    Optional<StudentProfile> findByUserId(Long userId);
    List<StudentProfile> findByBranch(String branch);
    List<StudentProfile> findByCgpaGreaterThanEqual(Double cgpa);
    List<StudentProfile> findByIsPlaced(Boolean isPlaced);
    List<StudentProfile> findByBranchAndCgpaGreaterThanEqual(String branch, Double cgpa);

    @Query("SELECT s FROM StudentProfile s WHERE s.isPlaced = false AND s.cgpa >= :minCgpa AND s.branch = :branch")
    List<StudentProfile> findEligibleStudents(Double minCgpa, String branch);
}