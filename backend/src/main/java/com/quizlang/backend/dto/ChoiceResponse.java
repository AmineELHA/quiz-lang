package com.quizlang.backend.dto;

public class ChoiceResponse {
    private Long id;
    private String choiceText;
    private Integer choiceOrder;
    // Note: isCorrect is intentionally NOT included for security
    
    public ChoiceResponse() {
    }
    
    public ChoiceResponse(Long id, String choiceText, Integer choiceOrder) {
        this.id = id;
        this.choiceText = choiceText;
        this.choiceOrder = choiceOrder;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getChoiceText() {
        return choiceText;
    }
    
    public void setChoiceText(String choiceText) {
        this.choiceText = choiceText;
    }
    
    public Integer getChoiceOrder() {
        return choiceOrder;
    }
    
    public void setChoiceOrder(Integer choiceOrder) {
        this.choiceOrder = choiceOrder;
    }
}
