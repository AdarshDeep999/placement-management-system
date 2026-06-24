package com.adarsh.placementmanager.repository;

import com.adarsh.placementmanager.entity.PlacementResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlacementResultRepository extends JpaRepository<PlacementResult, Long> {
    Optional<PlacementResult> findByStudentId(Long studentId);
    List<PlacementResult> findByCompanyId(Long companyId);

    @Query("SELECT p FROM PlacementResult p WHERE p.student.branch = :branch")
    List<PlacementResult> findByBranch(String branch);

    @Query("SELECT AVG(p.packageLpa) FROM PlacementResult p WHERE p.student.branch = :branch")
    Double findAvgPackageByBranch(String branch);

    @Query("SELECT COUNT(p) FROM PlacementResult p WHERE p.student.branch = :branch")
    Long countPlacedByBranch(String branch);
}