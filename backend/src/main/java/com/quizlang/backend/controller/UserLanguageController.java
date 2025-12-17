package com.quizlang.backend.controller;

import com.quizlang.backend.dto.AddLanguageRequest;
import com.quizlang.backend.dto.UserLanguageResponse;
import com.quizlang.backend.security.CustomUserDetailsService;
import com.quizlang.backend.service.UserLanguageService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/languages")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
public class UserLanguageController {
    
    private final UserLanguageService userLanguageService;
    
    public UserLanguageController(UserLanguageService userLanguageService) {
        this.userLanguageService = userLanguageService;
    }
    
    @GetMapping
    public ResponseEntity<List<UserLanguageResponse>> getUserLanguages(Authentication authentication) {
        Long userId = ((CustomUserDetailsService.UserPrincipal) authentication.getPrincipal()).getId();
        List<UserLanguageResponse> languages = userLanguageService.getUserLanguages(userId);
        return ResponseEntity.ok(languages);
    }
    
    @PostMapping
    public ResponseEntity<UserLanguageResponse> addLanguage(
            @Valid @RequestBody AddLanguageRequest request,
            Authentication authentication) {
        Long userId = ((CustomUserDetailsService.UserPrincipal) authentication.getPrincipal()).getId();
        UserLanguageResponse response = userLanguageService.addLanguage(userId, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{languageId}")
    public ResponseEntity<Void> removeLanguage(
            @PathVariable Long languageId,
            Authentication authentication) {
        Long userId = ((CustomUserDetailsService.UserPrincipal) authentication.getPrincipal()).getId();
        userLanguageService.removeLanguage(userId, languageId);
        return ResponseEntity.noContent().build();
    }
}
