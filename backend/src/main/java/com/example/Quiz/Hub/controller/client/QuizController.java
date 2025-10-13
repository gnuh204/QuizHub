package com.example.Quiz.Hub.controller.client;

import com.example.Quiz.Hub.payload.response.QuizDetailResponse;
import com.example.Quiz.Hub.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // ✅ Lấy danh sách quiz
    @GetMapping
    public ResponseEntity<List<QuizDetailResponse>> getAllQuizzes() {
        List<QuizDetailResponse> quizzes = quizService.getAllQuizDetails();
        return ResponseEntity.ok(quizzes);
    }
}
