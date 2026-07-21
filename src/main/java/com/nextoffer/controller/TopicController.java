package com.nextoffer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.nextoffer.service.TopicService;
import com.nextoffer.model.Topic;
import java.util.List;

@RestController
public class TopicController {
    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @GetMapping("/api/v1/topics")
    public List<Topic> getTopics() {
        return topicService.getTopics();
    }
}
