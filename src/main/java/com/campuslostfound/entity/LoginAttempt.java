package com.campuslostfound.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "login_attempts")
public class LoginAttempt {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String email;
    private int attemptCount = 0;
    private LocalDateTime lastAttempt;
    private boolean blocked = false;
    
    public LoginAttempt() {}
    
    public LoginAttempt(String email) {
        this.email = email;
        this.attemptCount = 1;
        this.lastAttempt = LocalDateTime.now();
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public int getAttemptCount() { return attemptCount; }
    public void setAttemptCount(int attemptCount) { this.attemptCount = attemptCount; }
    
    public LocalDateTime getLastAttempt() { return lastAttempt; }
    public void setLastAttempt(LocalDateTime lastAttempt) { this.lastAttempt = lastAttempt; }
    
    public boolean isBlocked() { return blocked; }
    public void setBlocked(boolean blocked) { this.blocked = blocked; }
    
    public void incrementAttempt() {
        this.attemptCount++;
        this.lastAttempt = LocalDateTime.now();
        if (this.attemptCount >= 5) {
            this.blocked = true;
        }
    }
}