package com.example.plugins.reports;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReportsConfiguration {

    @Bean
    public String reportsService() {
        return "Reports Service Bean";
    }
}