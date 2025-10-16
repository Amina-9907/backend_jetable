package com.jetable;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain (HttpSecurity http)  throws Exception {
        http.cors(cors -> cors.configurationSource(request -> {
            CorsConfiguration  config  =  new CorsConfiguration();
            config.setAllowedOrigins(List.of( "http://localhost:3000" ));
            config.setAllowedMethods(List.of( "*" ));
            return config;
        }));
        return http.build();
    }

}
