package com.quizlang.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String username;
    
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "chosen_language", nullable = false, length = 50)
    private String chosenLanguage;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "current_level", length = 2)
    private LanguageLevel currentLevel;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "has_taken_placement")
    private boolean hasTakenPlacement = false;
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizAttempt> quizAttempts = new ArrayList<>();
    
    public User() {
    }
    
    public User(Long id, String username, String email, String password, String chosenLanguage, 
                LanguageLevel currentLevel, LocalDateTime createdAt, LocalDateTime updatedAt, 
                boolean hasTakenPlacement, List<QuizAttempt> quizAttempts) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.chosenLanguage = chosenLanguage;
        this.currentLevel = currentLevel;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.hasTakenPlacement = hasTakenPlacement;
        this.quizAttempts = quizAttempts;
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getChosenLanguage() {
        return chosenLanguage;
    }
    
    public void setChosenLanguage(String chosenLanguage) {
        this.chosenLanguage = chosenLanguage;
    }
    
    public LanguageLevel getCurrentLevel() {
        return currentLevel;
    }
    
    public void setCurrentLevel(LanguageLevel currentLevel) {
        this.currentLevel = currentLevel;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public boolean isHasTakenPlacement() {
        return hasTakenPlacement;
    }
    
    public void setHasTakenPlacement(boolean hasTakenPlacement) {
        this.hasTakenPlacement = hasTakenPlacement;
    }
    
    public List<QuizAttempt> getQuizAttempts() {
        return quizAttempts;
    }
    
    public void setQuizAttempts(List<QuizAttempt> quizAttempts) {
        this.quizAttempts = quizAttempts;
    }
}
