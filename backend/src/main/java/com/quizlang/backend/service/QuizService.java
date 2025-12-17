package com.quizlang.backend.service;

import com.quizlang.backend.dto.*;
import com.quizlang.backend.entity.*;
import com.quizlang.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {
    
    @Autowired
    private QuizRepository quizRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private QuizAttemptRepository quizAttemptRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ChoiceRepository choiceRepository;
    
    @Autowired
    private UserAnswerRepository userAnswerRepository;
    
    public QuizResponse getPlacementQuiz(String language) {
        Quiz quiz = quizRepository.findByLanguageAndQuizType(language, QuizType.PLACEMENT)
                .orElseThrow(() -> new RuntimeException("Placement quiz not found for language: " + language));
        
        return mapToQuizResponse(quiz);
    }
    
    @Transactional
    public QuizResultResponse submitQuiz(QuizSubmissionRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Quiz quiz = quizRepository.findById(request.getQuizId())
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        
        // Calculate score
        int correctAnswers = 0;
        int totalQuestions = request.getAnswers().size();
        
        List<UserAnswer> userAnswers = new ArrayList<>();
        QuizAttempt attempt = new QuizAttempt();
        attempt.setUser(user);
        attempt.setQuiz(quiz);
        attempt.setTotalQuestions(totalQuestions);
        attempt.setStartedAt(LocalDateTime.now());
        
        for (QuizSubmissionRequest.AnswerRequest answerRequest : request.getAnswers()) {
            Question question = questionRepository.findById(answerRequest.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found"));
            
            Choice selectedChoice = choiceRepository.findById(answerRequest.getSelectedChoiceId())
                    .orElseThrow(() -> new RuntimeException("Choice not found"));
            
            boolean isCorrect = selectedChoice.getIsCorrect();
            if (isCorrect) {
                correctAnswers++;
            }
            
            UserAnswer userAnswer = new UserAnswer();
            userAnswer.setQuestion(question);
            userAnswer.setSelectedChoice(selectedChoice);
            userAnswer.setIsCorrect(isCorrect);
            userAnswer.setQuizAttempt(attempt);
            userAnswers.add(userAnswer);
        }
        
        double percentage = (correctAnswers * 100.0) / totalQuestions;
        LanguageLevel achievedLevel = calculateLevel(percentage);
        
        attempt.setCorrectAnswers(correctAnswers);
        attempt.setScore(correctAnswers * 5); // 5 points per correct answer
        attempt.setPercentage(percentage);
        attempt.setAchievedLevel(achievedLevel);
        attempt.setCompletedAt(LocalDateTime.now());
        attempt.setUserAnswers(userAnswers);
        
        QuizAttempt savedAttempt = quizAttemptRepository.save(attempt);
        
        // Update user's level if this is a placement quiz
        if (quiz.getQuizType() == QuizType.PLACEMENT) {
            user.setCurrentLevel(achievedLevel);
            user.setHasTakenPlacement(true);
            userRepository.save(user);
        }
        
        return mapToQuizResultResponse(savedAttempt, quiz);
    }
    
    public List<QuizResultResponse> getQuizHistory() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<QuizAttempt> attempts = quizAttemptRepository.findByUserIdOrderByCompletedAtDesc(user.getId());
        
        return attempts.stream()
                .map(attempt -> mapToQuizResultResponse(attempt, attempt.getQuiz()))
                .collect(Collectors.toList());
    }
    
    private LanguageLevel calculateLevel(double percentage) {
        if (percentage >= 81) {
            return LanguageLevel.C1;
        } else if (percentage >= 61) {
            return LanguageLevel.B2;
        } else if (percentage >= 41) {
            return LanguageLevel.B1;
        } else if (percentage >= 21) {
            return LanguageLevel.A2;
        } else {
            return LanguageLevel.A1;
        }
    }
    
    private QuizResponse mapToQuizResponse(Quiz quiz) {
        QuizResponse response = new QuizResponse();
        response.setId(quiz.getId());
        response.setTitle(quiz.getTitle());
        response.setDescription(quiz.getDescription());
        response.setLanguage(quiz.getLanguage());
        response.setQuizType(quiz.getQuizType().toString());
        response.setTotalQuestions(quiz.getTotalQuestions());
        
        List<QuestionResponse> questionResponses = quiz.getQuestions().stream()
                .map(this::mapToQuestionResponse)
                .collect(Collectors.toList());
        response.setQuestions(questionResponses);
        
        return response;
    }
    
    private QuestionResponse mapToQuestionResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setQuestionText(question.getQuestionText());
        response.setDifficulty(question.getDifficulty().toString());
        response.setCategory(question.getCategory());
        response.setPoints(question.getPoints());
        
        List<ChoiceResponse> choiceResponses = question.getChoices().stream()
                .map(this::mapToChoiceResponse)
                .collect(Collectors.toList());
        response.setChoices(choiceResponses);
        
        return response;
    }
    
    private ChoiceResponse mapToChoiceResponse(Choice choice) {
        ChoiceResponse response = new ChoiceResponse();
        response.setId(choice.getId());
        response.setChoiceText(choice.getChoiceText());
        response.setChoiceOrder(choice.getChoiceOrder());
        return response;
    }
    
    private QuizResultResponse mapToQuizResultResponse(QuizAttempt attempt, Quiz quiz) {
        QuizResultResponse response = new QuizResultResponse();
        response.setAttemptId(attempt.getId());
        response.setQuizId(quiz.getId());
        response.setQuizTitle(quiz.getTitle());
        response.setScore(attempt.getScore());
        response.setTotalQuestions(attempt.getTotalQuestions());
        response.setCorrectAnswers(attempt.getCorrectAnswers());
        response.setPercentage(attempt.getPercentage());
        response.setAchievedLevel(attempt.getAchievedLevel() != null ? attempt.getAchievedLevel().toString() : null);
        response.setCompletedAt(attempt.getCompletedAt());
        return response;
    }
}
