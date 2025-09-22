package com.example.core.config;

import org.pf4j.PluginManager;
import org.pf4j.spring.SpringPluginManager;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Pf4jConfig {

    @Bean
    public PluginManager pluginManager() {
        return new SpringPluginManager();
    }

}