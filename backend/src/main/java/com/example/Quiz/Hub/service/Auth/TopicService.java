package com.example.Quiz.Hub.service.Auth;

import com.example.Quiz.Hub.model.Topic;
import com.example.Quiz.Hub.repository.Auth.TopicRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    @Autowired
    private TopicRepository topicRepository;

    public List<Topic> getAllTopics() {
        return topicRepository.findAll();
    }
}
