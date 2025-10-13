package com.example.Quiz.Hub.payload.request.Auth;

import lombok.Data;
import java.util.List;

@Data
public class QuizRequest {
    private String title;
    private String description;
    private Long topicId;
    private List<QuestionRequest> questions;
}
