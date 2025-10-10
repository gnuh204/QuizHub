package com.example.Quiz.Hub.service.Auth;

import com.example.Quiz.Hub.model.Quiz;
import com.example.Quiz.Hub.repository.Auth.QuizRepository;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuizService {
    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    public Optional<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }
}
