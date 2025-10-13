package com.example.Quiz.Hub.controller.Auth;

import com.example.Quiz.Hub.payload.request.Auth.RegisterRequest;
import com.example.Quiz.Hub.payload.response.ApiResponse;
import com.example.Quiz.Hub.payload.response.JwtResponse;
import com.example.Quiz.Hub.security.CustomUserDetails;
import com.example.Quiz.Hub.security.jwt.JwtUtils;
import com.example.Quiz.Hub.service.Auth.AuthService;
import com.example.Quiz.Hub.service.Auth.OtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.Quiz.Hub.common.OtpStatus;
import org.springframework.security.core.AuthenticationException;
import com.example.Quiz.Hub.exception.Auth.RegistrationException;
import com.example.Quiz.Hub.model.User;
import com.example.Quiz.Hub.payload.request.Auth.LoginRequest;
import com.example.Quiz.Hub.payload.request.Auth.SenOtpRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;



@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    @Autowired
    private OtpService otpService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils jwtUtils;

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
          
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsernameOrEmail(), req.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            String jwt = jwtUtils.generateJwtToken(userDetails);
            String role = userDetails.getAuthorities().iterator().next().getAuthority();

            JwtResponse jwtResponse = new JwtResponse(
                jwt,
                userDetails.getId(),
                userDetails.getUsername(),
                userDetails.getEmail(),
                role
            );
            ApiResponse<Object> successResponse = new ApiResponse<>(
                true,
                "Login successful!",
                jwtResponse 
            );
            return ResponseEntity.ok(successResponse);
        } catch (AuthenticationException e) {
            ApiResponse<Object> errorResponse = new ApiResponse<>(false, "Invalid username/email or password.");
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

