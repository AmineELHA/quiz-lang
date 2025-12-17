package com.quizlang.backend.service;

import com.quizlang.backend.dto.AddLanguageRequest;
import com.quizlang.backend.dto.UserLanguageResponse;
import com.quizlang.backend.entity.User;
import com.quizlang.backend.entity.UserLanguage;
import com.quizlang.backend.repository.UserLanguageRepository;
import com.quizlang.backend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserLanguageService {
    
    private final UserLanguageRepository userLanguageRepository;
    private final UserRepository userRepository;
    
    public UserLanguageService(UserLanguageRepository userLanguageRepository, UserRepository userRepository) {
        this.userLanguageRepository = userLanguageRepository;
        this.userRepository = userRepository;
    }
    
    @Transactional
    public UserLanguageResponse addLanguage(Long userId, AddLanguageRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Check if user already has this language
        if (userLanguageRepository.existsByUserIdAndLanguage(userId, request.getLanguage())) {
            throw new RuntimeException("Language already added");
        }
        
        UserLanguage userLanguage = new UserLanguage();
        userLanguage.setUser(user);
        userLanguage.setLanguage(request.getLanguage());
        userLanguage.setHasTakenPlacement(false);
        
        UserLanguage saved = userLanguageRepository.save(userLanguage);
        
        return mapToResponse(saved);
    }
    
    @Transactional(readOnly = true)
    public List<UserLanguageResponse> getUserLanguages(Long userId) {
        return userLanguageRepository.findByUserId(userId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Transactional
    public void removeLanguage(Long userId, Long languageId) {
        UserLanguage userLanguage = userLanguageRepository.findById(languageId)
            .orElseThrow(() -> new RuntimeException("Language not found"));
        
        if (!userLanguage.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }
        
        userLanguageRepository.delete(userLanguage);
    }
    
    private UserLanguageResponse mapToResponse(UserLanguage userLanguage) {
        UserLanguageResponse response = new UserLanguageResponse();
        response.setId(userLanguage.getId());
        response.setLanguage(userLanguage.getLanguage());
        response.setCurrentLevel(userLanguage.getCurrentLevel() != null ? 
            userLanguage.getCurrentLevel().toString() : null);
        response.setHasTakenPlacement(userLanguage.isHasTakenPlacement());
        response.setAddedAt(userLanguage.getAddedAt() != null ? 
            userLanguage.getAddedAt().toString() : null);
        response.setLastQuizAt(userLanguage.getLastQuizAt() != null ? 
            userLanguage.getLastQuizAt().toString() : null);
        return response;
    }
}
