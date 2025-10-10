package com.example.Quiz.Hub.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "quizzes")
@Data
public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "topic_id")
    private Topic topic;

    private Double averageRating;
    private Integer totalRatings;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    private boolean isDeleted;

    // ✅ Liên kết tới danh sách câu hỏi
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // Cho phép serialize danh sách Question
    private List<Question> questions;
}
