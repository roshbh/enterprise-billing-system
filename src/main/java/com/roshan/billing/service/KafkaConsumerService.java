package com.roshan.billing.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

//Create Consumer Service

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "invoice-topic", groupId = "billing-group")
    public void listen(String message) {
        System.out.println("Received message: " + message);
    }
}
