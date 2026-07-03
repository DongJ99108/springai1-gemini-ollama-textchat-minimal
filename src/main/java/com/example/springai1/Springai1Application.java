package com.example.springai1;

import com.example.springai1.service.AiChatService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Springai1Application {

    public static void main(String[] args) {
        SpringApplication.run(Springai1Application.class, args);
    }

    @Bean
    CommandLineRunner runner(AiChatService aiChatService) {
        return args -> System.out.println("사용 가능한 AI provider: " + aiChatService.availableProviders());
    }
}
