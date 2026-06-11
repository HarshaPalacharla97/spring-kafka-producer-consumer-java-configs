package com.message.kafka.controller;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.message.kafka.service.ConsumerService;

@RestController
@RequestMapping("/kafka-consumer")
public class ConsumerController {

    @Autowired
    private ConsumerService service;

    @GetMapping("/consume-topic-aircraft")
    public ResponseEntity<String> consume(){

        String response = service.getMessage();
        return ResponseEntity.ok(response);
    }
    
}
