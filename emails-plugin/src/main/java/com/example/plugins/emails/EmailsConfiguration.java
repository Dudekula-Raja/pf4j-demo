package com.example.plugins.emails;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmailsConfiguration {

    @Bean
    public String emailsService() {
        return "Emails Service Bean";
    }
}