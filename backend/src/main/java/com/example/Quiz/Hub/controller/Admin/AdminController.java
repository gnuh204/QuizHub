package com.example.Quiz.Hub.controller.Admin;

import com.example.Quiz.Hub.payload.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<String>> getAdminDashboard() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Welcome Admin! Data for Admin Dashboard.", "Admin Data"));
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<String>> getAllUsers() {
        return ResponseEntity.ok(new ApiResponse<>(true, "List of all users.", "User 1, User 2, ..."));
    }
}
