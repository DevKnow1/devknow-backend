package com.devknow.config;

import com.devknow.auth.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public JwtService jwtService(AppProperties p) {
        return new JwtService(p.jwt().secret(), p.jwt().expiration());
    }
}
