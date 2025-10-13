package com.example.Quiz.Hub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Quiz.Hub.model.VerificationCode;

public interface VerificationRepository extends JpaRepository<VerificationCode, Long> {
     Optional<VerificationCode> findByEmail(String email);
     void deleteByEmail(String email);
     Optional<VerificationCode> findByEmailAndCode(String email, String code);
}
