package com.example.Quiz.Hub.payload.response;

import lombok.Data;
import java.util.List;

@Data
public class QuestionResponse {
    private Long id;
    private String content;
    private String imageUrl;
    private List<AnswerResponse> answers;
}
