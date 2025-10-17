package com.campuslostfound.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendItemFoundNotification(String ownerEmail, String itemTitle, String finderName, String finderEmail) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("campus.lostfound2025@gmail.com");
        message.setTo(ownerEmail);
        message.setSubject("Great News! Your Lost Item Has Been Found");
        message.setText("Dear Student,\n\n" +
                "We have great news! Your lost item '" + itemTitle + "' has been found!\n\n" +
                "Found by: " + finderName + "\n" +
                "Contact: " + finderEmail + "\n\n" +
                "Please contact the finder to arrange pickup of your item.\n\n" +
                "Best regards,\n" +
                "Campus Lost & Found Team");
        
        mailSender.send(message);
    }
    
    public void sendOtpEmail(String email, String otp) {
        try {
            System.out.println("Attempting to send email to: " + email);
            System.out.println("Using SMTP host: smtp.gmail.com");
            System.out.println("Using username: campus.lostfound2025@gmail.com");
            
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("campus.lostfound2025@gmail.com");
            message.setTo(email);
            message.setSubject("Campus Lost & Found - Email Verification OTP");
            message.setText("Dear User,\n\nYour OTP for Campus Lost & Found email verification is: " + otp + "\n\nThis OTP will expire in 1 minute.\n\nPlease do not share this OTP with anyone.\n\nBest regards,\nCampus Lost & Found Team");
            
            mailSender.send(message);
            System.out.println("✅ OTP email sent successfully to: " + email);
        } catch (Exception e) {
            System.err.println("❌ SMTP Error Details:");
            System.err.println("Error Type: " + e.getClass().getSimpleName());
            System.err.println("Error Message: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Root Cause: " + e.getCause().getMessage());
            }
            e.printStackTrace();
            
            // Temporary fallback - show OTP in console
            System.out.println("\n=== TEMPORARY OTP (Email Failed) ===");
            System.out.println("Email: " + email);
            System.out.println("OTP: " + otp);
            System.out.println("===================================\n");
        }
    }
}