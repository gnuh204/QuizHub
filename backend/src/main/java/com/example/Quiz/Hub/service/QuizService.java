package com.example.Quiz.Hub.service;

import com.example.Quiz.Hub.model.Quiz;
import com.example.Quiz.Hub.model.Question;
import com.example.Quiz.Hub.model.Answer;
import com.example.Quiz.Hub.payload.response.AnswerResponse;
import com.example.Quiz.Hub.payload.response.QuestionResponse;
import com.example.Quiz.Hub.payload.response.QuizDetailResponse;
import com.example.Quiz.Hub.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }

    /**
     * ✅ Lấy danh sách tất cả quiz (bao gồm câu hỏi và đáp án)
     */
    public List<QuizDetailResponse> getAllQuizDetails() {
        return quizRepository.findAll().stream()
                .filter(q -> !q.isDeleted()) // bỏ quiz đã xóa
                .map(this::mapQuizToResponse)
                .collect(Collectors.toList());
    }

    /**
     * ✅ Map từ entity Quiz → DTO QuizDetailResponse
     */
    private QuizDetailResponse mapQuizToResponse(Quiz quiz) {
        QuizDetailResponse dto = new QuizDetailResponse();
        dto.setId(quiz.getId());
        dto.setTitle(quiz.getTitle());
        dto.setDescription(quiz.getDescription());

        if (quiz.getTopic() != null) {
            dto.setTopicId(quiz.getTopic().getId());
            dto.setTopicName(quiz.getTopic().getName());
        }

        if (quiz.getUser() != null) {
            dto.setUserName(quiz.getUser().getUsername());
        }

        List<QuestionResponse> questionResponses = quiz.getQuestions()
                .stream()
                .map(this::mapQuestionToResponse)
                .collect(Collectors.toList());

        dto.setQuestions(questionResponses);
        return dto;
    }

    private QuestionResponse mapQuestionToResponse(Question question) {
        QuestionResponse qr = new QuestionResponse();
        qr.setId(question.getId());
        qr.setContent(question.getContent());
        qr.setImageUrl(question.getImageUrl());

        List<AnswerResponse> answerResponses = question.getAnswers()
                .stream()
                .map(this::mapAnswerToResponse)
                .collect(Collectors.toList());

        qr.setAnswers(answerResponses);
        return qr;
    }

    private AnswerResponse mapAnswerToResponse(Answer answer) {
        AnswerResponse ar = new AnswerResponse();
        ar.setId(answer.getId());
        ar.setContent(answer.getContent());
        ar.setCorrect(answer.isCorrect());
        return ar;
    }
}
