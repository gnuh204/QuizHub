package com.example.Quiz.Hub.payload.request.Auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SenOtpRequest {
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Code is required")
    private String code;
}
