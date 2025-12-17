package com.quizlang.backend.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class QuizSubmissionRequest {
    
    @NotNull(message = "Quiz ID is required")
    private Long quizId;
    
    @NotEmpty(message = "Answers are required")
    private List<AnswerRequest> answers;
    
    public QuizSubmissionRequest() {
    }
    
    public QuizSubmissionRequest(Long quizId, List<AnswerRequest> answers) {
        this.quizId = quizId;
        this.answers = answers;
    }
    
    // Getters and Setters
    public Long getQuizId() {
        return quizId;
    }
    
    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }
    
    public List<AnswerRequest> getAnswers() {
        return answers;
    }
    
    public void setAnswers(List<AnswerRequest> answers) {
        this.answers = answers;
    }
    
    // Inner class
    public static class AnswerRequest {
        @NotNull(message = "Question ID is required")
        private Long questionId;
        
        @NotNull(message = "Selected choice ID is required")
        private Long selectedChoiceId;
        
        public AnswerRequest() {
        }
        
        public AnswerRequest(Long questionId, Long selectedChoiceId) {
            this.questionId = questionId;
            this.selectedChoiceId = selectedChoiceId;
        }
        
        // Getters and Setters
        public Long getQuestionId() {
            return questionId;
        }
        
        public void setQuestionId(Long questionId) {
            this.questionId = questionId;
        }
        
        public Long getSelectedChoiceId() {
            return selectedChoiceId;
        }
        
        public void setSelectedChoiceId(Long selectedChoiceId) {
            this.selectedChoiceId = selectedChoiceId;
        }
    }
}
