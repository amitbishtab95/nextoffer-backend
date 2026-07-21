package com.nextoffer.service;

import com.nextoffer.model.Topic;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {
    public List<Topic> getTopics(){
        Topic java = new Topic();
        java.setId(1L);
        java.setName("Java");
        java.setCompleted(false);
        java.setConfidence(5);

        Topic spring = new Topic();
        spring.setId(2L);
        spring.setName("Spring Boot");
        spring.setCompleted(false);
        spring.setConfidence(3);

        return List.of(java,spring);
    }
}