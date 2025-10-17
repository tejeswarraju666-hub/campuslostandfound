package com.campuslostfound.repository;

import com.campuslostfound.entity.OtpVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Repository
public interface OtpVerificationRepository extends JpaRepository<OtpVerification, Long> {
    
    Optional<OtpVerification> findByContactAndTypeAndVerifiedFalse(String contact, String type);
    
    @Modifying
    @Transactional
    void deleteByContactAndType(String contact, String type);
}