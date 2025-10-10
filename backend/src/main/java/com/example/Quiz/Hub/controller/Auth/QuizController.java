 package com.example.Quiz.Hub.controller.Auth;

import com.example.Quiz.Hub.model.Quiz;
import com.example.Quiz.Hub.service.Auth.QuizService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/client/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {

    private final QuizService quizService;

    // ✅ Constructor Injection
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // ✅ Endpoint GET /client/quizzes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Quiz> getQuizDetail(@PathVariable Long id) {
        return quizService.getQuizById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
