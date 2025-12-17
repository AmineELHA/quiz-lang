package com.quizlang.backend.dto;

public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private String chosenLanguage;
    private String currentLevel;
    private boolean hasTakenPlacement;
    
    public AuthResponse() {
    }
    
    public AuthResponse(String token, Long id, String username, String email, 
                       String chosenLanguage, String currentLevel, boolean hasTakenPlacement) {
        this.token = token;
        this.id = id;
        this.username = username;
        this.email = email;
        this.chosenLanguage = chosenLanguage;
        this.currentLevel = currentLevel;
        this.hasTakenPlacement = hasTakenPlacement;
    }
    
    public AuthResponse(String token, String type, Long id, String username, String email, 
                       String chosenLanguage, String currentLevel, boolean hasTakenPlacement) {
        this.token = token;
        this.type = type;
        this.id = id;
        this.username = username;
        this.email = email;
        this.chosenLanguage = chosenLanguage;
        this.currentLevel = currentLevel;
        this.hasTakenPlacement = hasTakenPlacement;
    }
    
    // Getters and Setters
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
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
    
    public String getChosenLanguage() {
        return chosenLanguage;
    }
    
    public void setChosenLanguage(String chosenLanguage) {
        this.chosenLanguage = chosenLanguage;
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
}
