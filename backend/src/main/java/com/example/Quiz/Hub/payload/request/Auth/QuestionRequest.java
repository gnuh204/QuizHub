package com.example.Quiz.Hub.payload.request.Auth;

import lombok.Data;
import java.util.List;

@Data
public class QuestionRequest {
    private String content;
    private List<AnswerRequest> answers;
}
