package com.attendence.attendance_manager.config;

import jakarta.annotation.PostConstruct;
import nu.pattern.OpenCV;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
    @PostConstruct
    public void initOpenCV() {
        nu.pattern.OpenCV.loadLocally();
        System.out.println("OpenCV Loaded successfully!");
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
