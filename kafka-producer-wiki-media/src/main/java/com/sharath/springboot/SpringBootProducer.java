package com.sharath.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;


@SpringBootApplication
public class SpringBootProducer {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootProducer.class);
    }

}