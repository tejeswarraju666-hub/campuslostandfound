package com.campuslostfound.service;

import com.campuslostfound.dto.UserDTO;
import com.campuslostfound.entity.LoginAttempt;
import com.campuslostfound.entity.User;
import com.campuslostfound.repository.LoginAttemptRepository;
import com.campuslostfound.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private LoginAttemptRepository loginAttemptRepository;
    
    public User registerUser(UserDTO dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        return userService.createUser(dto);
    }
    
    public User login(String email, String password) {
        // Check for admin login
        if ("99240040990".equals(email) && "TRJRJSJT@2025".equals(password)) {
            User admin = new User();
            admin.setId(1L);
            admin.setName("Administrator");
            admin.setEmail("admin@campus.com");
            admin.setRole(User.UserRole.ADMIN);
            return admin;
        }
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        
        if (!user.getPassword().equals(password)) {
            recordFailedAttempt(email);
            throw new RuntimeException("Invalid credentials");
        }
        
        // Reset attempts on successful login
        resetLoginAttempts(email);
        return user;
    }
    
    public boolean isAccountBlocked(String email) {
        return loginAttemptRepository.findByEmail(email)
                .map(LoginAttempt::isBlocked)
                .orElse(false);
    }
    
    private void recordFailedAttempt(String email) {
        LoginAttempt attempt = loginAttemptRepository.findByEmail(email)
                .orElse(new LoginAttempt(email));
        
        attempt.incrementAttempt();
        loginAttemptRepository.save(attempt);
    }
    
    private void resetLoginAttempts(String email) {
        loginAttemptRepository.findByEmail(email)
                .ifPresent(attempt -> {
                    attempt.setAttemptCount(0);
                    attempt.setBlocked(false);
                    loginAttemptRepository.save(attempt);
                });
    }
}