package com.message.kafka.service;

import java.lang.System.LoggerFinder;
import java.util.concurrent.CompletableFuture;

import org.apache.commons.logging.Log;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import com.message.kafka.dto.Aircraft;


@Service
public class ProducerService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    
    private static final Logger log =
        LoggerFactory.getLogger(ProducerService.class);

    public String produceEventsToKafkaPartitions(Aircraft aircraft){
        try{
        CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send("aircraft-details-topic", "aircraft-data", aircraft);
        future.whenComplete((result, ex) -> {
            if(ex==null){
                log.info("Sent message = ["+ aircraft.toString()+" ]"+" with Offset [ "+ result.getRecordMetadata().offset()+" ]");
                
            } else {
                log.info("Unable to send message [ "+aircraft.toString() +" ] due to : "+ex.getMessage());
            }
        });
        return "Kafka Message Produced Successfully.....";

    }catch(Exception e){
        log.error("ERROR :: ", e);
        return "Kafka Message failed :: "+e.getMessage();
    }
    
    
    }


}
