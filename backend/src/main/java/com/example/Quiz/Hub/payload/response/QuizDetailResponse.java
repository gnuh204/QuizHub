package com.example.Quiz.Hub.payload.response;

import lombok.Data;
import java.util.List;

@Data
public class QuizDetailResponse {
    private Long id;
    private String title;
    private String description;
    private Long topicId;
    private String topicName;
    private String userName;
    private List<QuestionResponse> questions;

    public QuizDetailResponse(Long id, String title, String description, List<QuestionResponse> questions) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.questions = questions;
    }

    // Có thể thêm constructor mặc định nếu cần
    public QuizDetailResponse() {}
}
