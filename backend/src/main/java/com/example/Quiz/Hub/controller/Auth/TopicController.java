package com.example.Quiz.Hub.controller.Auth;

import com.example.Quiz.Hub.model.Topic;
import com.example.Quiz.Hub.service.Auth.TopicService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client/topics")
@CrossOrigin(origins = "*")  // Cho phép frontend gọi API
public class TopicController {

    @Autowired
    private TopicService topicService;

    @GetMapping
    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }
}
