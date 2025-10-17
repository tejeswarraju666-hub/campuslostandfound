package com.campuslostfound.repository;

import com.campuslostfound.entity.LoginAttempt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LoginAttemptRepository extends JpaRepository<LoginAttempt, Long> {
    
    Optional<LoginAttempt> findByEmail(String email);
}