package com.sharath.springboot.consumer;

import com.sharath.springboot.pojo.Wikimedia;
import com.sharath.springboot.repository.WikimediaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class WikimediaKafkaConsumer {
    private static final Logger LOGGER = LoggerFactory.getLogger(WikimediaKafkaConsumer.class);

    private final WikimediaRepository repository;

    public WikimediaKafkaConsumer(WikimediaRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(topics = "wikimedia", groupId = "wikimedia-group")
    public void consume(String eventMessage) {

        LOGGER.info("📥Event Message received from Kafka: {}",eventMessage);

        // You can process JSON here (parse/filter/store)
        Wikimedia data = new Wikimedia(eventMessage);
        repository.save(data);
    }

}