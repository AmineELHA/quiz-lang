package com.quizlang.backend.dto;

public class UserLanguageResponse {
    private Long id;
    private String language;
    private String currentLevel;
    private boolean hasTakenPlacement;
    private String addedAt;
    private String lastQuizAt;
    
    public UserLanguageResponse() {
    }
    
    public UserLanguageResponse(Long id, String language, String currentLevel, 
                               boolean hasTakenPlacement, String addedAt, String lastQuizAt) {
        this.id = id;
        this.language = language;
        this.currentLevel = currentLevel;
        this.hasTakenPlacement = hasTakenPlacement;
        this.addedAt = addedAt;
        this.lastQuizAt = lastQuizAt;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public String getCurrentLevel() {
        return currentLevel;
    }
    
    public void setCurrentLevel(String currentLevel) {
        this.currentLevel = currentLevel;
    }
    
    public boolean isHasTakenPlacement() {
        return hasTakenPlacement;
    }
    
    public void setHasTakenPlacement(boolean hasTakenPlacement) {
        this.hasTakenPlacement = hasTakenPlacement;
    }
    
    public String getAddedAt() {
        return addedAt;
    }
    
    public void setAddedAt(String addedAt) {
        this.addedAt = addedAt;
    }
    
    public String getLastQuizAt() {
        return lastQuizAt;
    }
    
    public void setLastQuizAt(String lastQuizAt) {
        this.lastQuizAt = lastQuizAt;
    }
}
