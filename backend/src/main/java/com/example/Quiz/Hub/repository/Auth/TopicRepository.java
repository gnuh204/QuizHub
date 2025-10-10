package com.example.Quiz.Hub.repository.Auth;

import com.example.Quiz.Hub.model.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {
}
