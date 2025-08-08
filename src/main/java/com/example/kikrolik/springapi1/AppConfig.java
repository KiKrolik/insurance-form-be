package com.example.kikrolik.springapi1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public InsuranceCalculatorService insuranceCalculatorService() {
        return new InsuranceCalculatorService();
    }
}