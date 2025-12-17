package com.quizlang.backend.controller;

import com.quizlang.backend.dto.QuizResponse;
import com.quizlang.backend.dto.QuizResultResponse;
import com.quizlang.backend.dto.QuizSubmissionRequest;
import com.quizlang.backend.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@CrossOrigin(origins = "*")
public class QuizController {
    
    @Autowired
    private QuizService quizService;
    
    @GetMapping("/placement")
    public ResponseEntity<QuizResponse> getPlacementQuiz(@RequestParam String language) {
        QuizResponse quiz = quizService.getPlacementQuiz(language);
        return ResponseEntity.ok(quiz);
    }
    
    @PostMapping("/submit")
    public ResponseEntity<QuizResultResponse> submitQuiz(@Valid @RequestBody QuizSubmissionRequest request) {
        QuizResultResponse result = quizService.submitQuiz(request);
        return ResponseEntity.ok(result);
    }
    
    @GetMapping("/history")
    public ResponseEntity<List<QuizResultResponse>> getQuizHistory() {
        List<QuizResultResponse> history = quizService.getQuizHistory();
        return ResponseEntity.ok(history);
    }
}
