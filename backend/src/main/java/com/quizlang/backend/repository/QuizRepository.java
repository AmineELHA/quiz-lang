package com.quizlang.backend.repository;

import com.quizlang.backend.entity.Quiz;
import com.quizlang.backend.entity.QuizType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByLanguage(String language);
    List<Quiz> findByQuizType(QuizType quizType);
    Optional<Quiz> findByLanguageAndQuizType(String language, QuizType quizType);
}
