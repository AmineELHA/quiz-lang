package com.quizlang.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AddLanguageRequest {
    
    @NotBlank(message = "Language is required")
    @Size(max = 50, message = "Language must not exceed 50 characters")
    private String language;
    
    public AddLanguageRequest() {
    }
    
    public AddLanguageRequest(String language) {
        this.language = language;
    }
    
    // Getters and Setters
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
}
