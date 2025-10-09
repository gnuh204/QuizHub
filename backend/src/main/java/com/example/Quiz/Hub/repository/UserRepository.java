package com.example.Quiz.Hub.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Quiz.Hub.model.User;

public interface UserRepository  extends JpaRepository<User, Long> {
      
}
