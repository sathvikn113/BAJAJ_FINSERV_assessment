package com.bajajfinservhealth;

import com.bajajfinservhealth.service.WebhookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WebhookQualifierApplication {

    public static void main(String[] args) {
        System.exit(SpringApplication.exit(SpringApplication.run(WebhookQualifierApplication.class, args)));
    }

    @Bean
    public CommandLineRunner run(WebhookService webhookService) {
        return args -> webhookService.executeWorkflow();
    }
}