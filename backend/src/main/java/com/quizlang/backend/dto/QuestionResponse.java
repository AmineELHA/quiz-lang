package com.quizlang.backend.dto;

import java.util.List;

public class QuestionResponse {
    private Long id;
    private String questionText;
    private String difficulty;
    private String category;
    private Integer points;
    private List<ChoiceResponse> choices;
    
    public QuestionResponse() {
    }
    
    public QuestionResponse(Long id, String questionText, String difficulty, 
                          String category, Integer points, List<ChoiceResponse> choices) {
        this.id = id;
        this.questionText = questionText;
        this.difficulty = difficulty;
        this.category = category;
        this.points = points;
        this.choices = choices;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getQuestionText() {
        return questionText;
    }
    
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    
    public String getDifficulty() {
        return difficulty;
    }
    
    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public Integer getPoints() {
        return points;
    }
    
    public void setPoints(Integer points) {
        this.points = points;
    }
    
    public List<ChoiceResponse> getChoices() {
        return choices;
    }
    
    public void setChoices(List<ChoiceResponse> choices) {
        this.choices = choices;
    }
}
