package com.quizlang.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_languages", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "language"})
})
public class UserLanguage {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false, length = 50)
    private String language;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "current_level", length = 2)
    private LanguageLevel currentLevel;
    
    @Column(name = "has_taken_placement")
    private boolean hasTakenPlacement = false;
    
    @Column(name = "added_at", nullable = false, updatable = false)
    private LocalDateTime addedAt;
    
    @Column(name = "last_quiz_at")
    private LocalDateTime lastQuizAt;
    
    public UserLanguage() {
    }
    
    public UserLanguage(Long id, User user, String language, LanguageLevel currentLevel, 
                       boolean hasTakenPlacement, LocalDateTime addedAt, LocalDateTime lastQuizAt) {
        this.id = id;
        this.user = user;
        this.language = language;
        this.currentLevel = currentLevel;
        this.hasTakenPlacement = hasTakenPlacement;
        this.addedAt = addedAt;
        this.lastQuizAt = lastQuizAt;
    }
    
    @PrePersist
    protected void onCreate() {
        addedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public LanguageLevel getCurrentLevel() {
        return currentLevel;
    }
    
    public void setCurrentLevel(LanguageLevel currentLevel) {
        this.currentLevel = currentLevel;
    }
    
    public boolean isHasTakenPlacement() {
        return hasTakenPlacement;
    }
    
    public void setHasTakenPlacement(boolean hasTakenPlacement) {
        this.hasTakenPlacement = hasTakenPlacement;
    }
    
    public LocalDateTime getAddedAt() {
        return addedAt;
    }
    
    public void setAddedAt(LocalDateTime addedAt) {
        this.addedAt = addedAt;
    }
    
    public LocalDateTime getLastQuizAt() {
        return lastQuizAt;
    }
    
    public void setLastQuizAt(LocalDateTime lastQuizAt) {
        this.lastQuizAt = lastQuizAt;
    }
}
