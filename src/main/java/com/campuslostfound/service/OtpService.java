package com.campuslostfound.service;

import com.campuslostfound.entity.OtpVerification;
import com.campuslostfound.repository.OtpVerificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class OtpService {
    
    @Autowired
    private OtpVerificationRepository otpRepository;
    
    @Autowired
    private EmailService emailService;
    
    public String generateOtp() {
        return String.format("%06d", new Random().nextInt(999999));
    }
    
    public void sendEmailOtp(String email) {
        String otp = generateOtp();
        
        // Delete existing OTP
        otpRepository.deleteByContactAndType(email, "EMAIL");
        
        // Save new OTP
        OtpVerification otpVerification = new OtpVerification(email, otp, "EMAIL");
        otpRepository.save(otpVerification);
        
        // Send email (with console fallback)
        emailService.sendOtpEmail(email, otp);
    }
    
    public void sendMobileOtp(String mobile) {
        String otp = generateOtp();
        
        // Delete existing OTP
        otpRepository.deleteByContactAndType(mobile, "MOBILE");
        
        // Save new OTP
        OtpVerification otpVerification = new OtpVerification(mobile, otp, "MOBILE");
        otpRepository.save(otpVerification);
        
        // In real implementation, integrate with SMS service
        System.out.println("SMS OTP for " + mobile + ": " + otp);
    }
    
    public boolean verifyOtp(String contact, String otp, String type) {
        return otpRepository.findByContactAndTypeAndVerifiedFalse(contact, type)
            .map(otpVerification -> {
                if (!otpVerification.isExpired() && otpVerification.getOtp().equals(otp)) {
                    otpVerification.setVerified(true);
                    otpRepository.save(otpVerification);
                    return true;
                }
                return false;
            }).orElse(false);
    }
}