package com.example.Quiz.Hub.repository;

import com.example.Quiz.Hub.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface QuizRepository extends JpaRepository<Quiz, Long> {

    @Query("SELECT DISTINCT q FROM Quiz q " +
           "LEFT JOIN FETCH q.questions qu " +
           "LEFT JOIN FETCH qu.answers a " +
           "WHERE q.id = :id AND q.isDeleted = false")
    List<Quiz> findByIdWithQuestionsAndAnswers(@Param("id") Long id);
}
