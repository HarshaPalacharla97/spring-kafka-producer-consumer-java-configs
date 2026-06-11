package com.message.kafka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.message.kafka.dto.Aircraft;
import com.message.kafka.service.ProducerService;

@RestController
@RequestMapping("/kafka-producer")
public class ProducerController {

    @Autowired
    private ProducerService service;

    @PostMapping("/aircraft-event")
    public ResponseEntity<String> produceEventsToKafka(@RequestBody Aircraft aircraft){

        String response = service.produceEventsToKafkaPartitions(aircraft);
        return ResponseEntity.ok(response);

    }

}
