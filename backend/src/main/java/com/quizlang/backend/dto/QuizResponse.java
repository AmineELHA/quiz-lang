package com.quizlang.backend.dto;

import java.util.List;

public class QuizResponse {
    private Long id;
    private String title;
    private String description;
    private String language;
    private String quizType;
    private Integer totalQuestions;
    private List<QuestionResponse> questions;
    
    public QuizResponse() {
    }
    
    public QuizResponse(Long id, String title, String description, String language, 
                       String quizType, Integer totalQuestions, List<QuestionResponse> questions) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.language = language;
        this.quizType = quizType;
        this.totalQuestions = totalQuestions;
        this.questions = questions;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public String getQuizType() {
        return quizType;
    }
    
    public void setQuizType(String quizType) {
        this.quizType = quizType;
    }
    
    public Integer getTotalQuestions() {
        return totalQuestions;
    }
    
    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    
    public List<QuestionResponse> getQuestions() {
        return questions;
    }
    
    public void setQuestions(List<QuestionResponse> questions) {
        this.questions = questions;
    }
}
