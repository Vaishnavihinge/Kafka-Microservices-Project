package com.kafkaproducerservice.controller;

import com.kafkaproducerservice.dto.Order;
import com.kafkaproducerservice.service.KafkaProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducerService kafkaProducerService;

    public KafkaController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping("/send")
    public String sendOrder(@RequestBody Order order){

        kafkaProducerService.sendOrder(order);
        return "Order sent successfully";
    }
}
