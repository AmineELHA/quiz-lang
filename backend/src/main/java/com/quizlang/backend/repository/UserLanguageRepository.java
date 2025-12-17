package com.quizlang.backend.repository;

import com.quizlang.backend.entity.UserLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserLanguageRepository extends JpaRepository<UserLanguage, Long> {
    
    List<UserLanguage> findByUserId(Long userId);
    
    Optional<UserLanguage> findByUserIdAndLanguage(Long userId, String language);
    
    boolean existsByUserIdAndLanguage(Long userId, String language);
}
