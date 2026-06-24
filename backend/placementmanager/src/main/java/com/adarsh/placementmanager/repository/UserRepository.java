package com.adarsh.placementmanager.repository;

import com.adarsh.placementmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email); //Instead of giving you User directly — it gives you a box that might contain a User, or might be empty.
    //You're forced to check before using it — Java won't let you ignore the possibility of "not found."
    Boolean existsByEmail(String email);
}