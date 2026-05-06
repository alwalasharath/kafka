package com.sharath.springboot.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;




@Service
public class WikiMediaProducer {
    private static final Logger LOGGER = LoggerFactory.getLogger(WikiMediaProducer.class);

    private static final String TOPIC = "wikimedia";


    private KafkaTemplate<String, String> kafkaTemplate;

    public WikiMediaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        kafkaTemplate.send(TOPIC, message);
    }
}
