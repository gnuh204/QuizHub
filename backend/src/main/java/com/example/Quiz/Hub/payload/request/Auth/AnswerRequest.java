package com.example.Quiz.Hub.payload.request.Auth;

import lombok.Data;

@Data
public class AnswerRequest {
    private String content;
    private boolean correct;
}
