package com.example.Quiz.Hub.payload.response;

import lombok.Data;

@Data
public class AnswerResponse {
    private Long id;
    private String content;
    private boolean isCorrect; // nếu muốn admin mới thấy, bạn có thể remove khi trả cho client
}
