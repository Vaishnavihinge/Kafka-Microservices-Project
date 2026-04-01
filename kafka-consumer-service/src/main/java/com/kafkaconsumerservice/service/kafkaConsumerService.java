package com.kafkaconsumerservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class kafkaConsumerService {

    @KafkaListener(topics = "order-topic", groupId = "my-group")
    public void consume(String message){

        System.out.println("Received Order Id: " + message);

    }
}
