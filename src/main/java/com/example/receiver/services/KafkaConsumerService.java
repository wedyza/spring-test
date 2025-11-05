package com.example.receiver.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "employees", groupId = "group_id")
    public void consume(String message) {
        System.out.println("Message received: " + message);
    }
}