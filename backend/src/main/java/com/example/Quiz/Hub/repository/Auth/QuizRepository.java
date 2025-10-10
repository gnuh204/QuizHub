package com.example.Quiz.Hub.repository.Auth;

import com.example.Quiz.Hub.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
}

