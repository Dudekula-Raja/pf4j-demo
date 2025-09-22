package com.example.plugins.leads;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LeadsConfiguration {

    @Bean
    public String leadsService() {
        return "Leads Service Bean";
    }
}