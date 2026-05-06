package com.sharath.springboot.config;


import com.sharath.springboot.handler.WikimediaChangeHandler;
import com.sharath.springboot.handler.WikimediaStreamClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WikimediaRunner {

    @Bean
    CommandLineRunner commandLineRunner(WikimediaChangeHandler handler) {
        return args -> {
            WikimediaStreamClient client = new WikimediaStreamClient();
            client.connect(handler);
        };
    }
}