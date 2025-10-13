package com.example.Quiz.Hub.controller.Auth;

import com.example.Quiz.Hub.payload.request.Auth.RegisterRequest;
import com.example.Quiz.Hub.payload.response.ApiResponse;
import com.example.Quiz.Hub.service.Auth.AuthService;
import com.example.Quiz.Hub.service.Auth.OtpService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import lombok.val;

import com.example.Quiz.Hub.common.OtpStatus;
import com.example.Quiz.Hub.exception.Auth.AuthenticationException;
import com.example.Quiz.Hub.exception.Auth.RegistrationException;
import com.example.Quiz.Hub.model.User;
import com.example.Quiz.Hub.payload.request.Auth.LoginRequest;
import com.example.Quiz.Hub.payload.request.Auth.SenOtpRequest;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private OtpService otpService;

      @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> register(@Valid @RequestBody RegisterRequest req) {
        try {
            User newUser = authService.registerUser(req);
            otpService.generateAndSendOtp(newUser.getEmail(), newUser.getUsername());
            ApiResponse<Object> successResponse = new ApiResponse<>(true, "User registered successfully!", newUser);
            return new ResponseEntity<>(successResponse, HttpStatus.CREATED);
        } catch (RegistrationException e) {
            ApiResponse<Object> errorResponse = new ApiResponse<>(false, e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            ApiResponse<Object> errorResponse = new ApiResponse<>(false, "An unexpected error occurred during registration.");
            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Object>> login(@Valid @RequestBody LoginRequest req) {
        try {
            User user = authService.login(req);
            ApiResponse<Object> successResponse = new ApiResponse<>(
                true,
                "Login successful!",
                user 
            );
            return ResponseEntity.ok(successResponse);
        } catch (AuthenticationException e) {
            ApiResponse<Object> errorResponse = new ApiResponse<>(false, e.getMessage());
            return new ResponseEntity<>(errorResponse, HttpStatus.UNAUTHORIZED);
        }
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<Object>> verifyOtp(@Valid @RequestBody SenOtpRequest req) {
        String email = req.getEmail();
        String code = req.getCode();
        OtpStatus status = otpService.verifyOtp(email, code);
        switch (status) {
            case VERIFIED:
                return ResponseEntity.ok(new ApiResponse<>(true, "OTP verified successfully."));
            case EXPIRED:
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ApiResponse<>(false, "OTP has expired. Please request a new one."));
            case INVALID:
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new ApiResponse<>(false, "Invalid OTP. Please try again."));
            default:
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(new ApiResponse<>(false, "An unexpected error occurred during OTP verification."));
 }
}

}

