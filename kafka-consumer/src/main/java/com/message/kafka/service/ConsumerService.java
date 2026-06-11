package com.message.kafka.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.message.kafka.dto.Aircraft;

@Service
public class ConsumerService {

    private String message;

    private static final Logger log = LoggerFactory.getLogger(ConsumerService.class);


    @KafkaListener(topics = "aircraft-details-topic", groupId="aircraft-consumer")
    public void consumeEventFromKafkaServer(Aircraft aircraft){

        try{            
            if(aircraft != null){
                message = aircraft+" consumed from the Kafka topic";
                log.info("Aircraft info :: "+message);
            }else {
                throw new NullPointerException(); 
            }
        }catch(Exception e){
            log.error("Error :: ", message);
        }

    }

    public String getMessage() {
        return message;
    }


    

    
}
