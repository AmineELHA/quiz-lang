package com.quizlang.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "choices")
public class Choice {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String choiceText;
    
    @Column(name = "is_correct", nullable = false)
    private Boolean isCorrect = false;
    
    @Column(name = "choice_order")
    private Integer choiceOrder;
    
    public Choice() {
    }
    
    public Choice(Long id, Question question, String choiceText, Boolean isCorrect, Integer choiceOrder) {
        this.id = id;
        this.question = question;
        this.choiceText = choiceText;
        this.isCorrect = isCorrect;
        this.choiceOrder = choiceOrder;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Question getQuestion() {
        return question;
    }
    
    public void setQuestion(Question question) {
        this.question = question;
    }
    
    public String getChoiceText() {
        return choiceText;
    }
    
    public void setChoiceText(String choiceText) {
        this.choiceText = choiceText;
    }
    
    public Boolean getIsCorrect() {
        return isCorrect;
    }
    
    public void setIsCorrect(Boolean isCorrect) {
        this.isCorrect = isCorrect;
    }
    
    public Integer getChoiceOrder() {
        return choiceOrder;
    }
    
    public void setChoiceOrder(Integer choiceOrder) {
        this.choiceOrder = choiceOrder;
    }
}
