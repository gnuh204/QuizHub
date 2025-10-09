package com.example.Quiz.Hub.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
    private String password;
    private String role; // 'user', 'admin'
    private boolean isDeleted;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}