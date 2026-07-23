package com.evelyn.trendtracker.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configures web-related application settings.
 *
 * Defines cross-origin rules and other MVC configuration required
 * for communication between the Spring Boot backend and frontend
 * clients.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final String frontendUrl;

    public WebConfig(
            @Value("${frontend.url}") String frontendUrl
    ) {
        this.frontendUrl = frontendUrl;
    }

    @Override
    public void addCorsMappings(
            CorsRegistry registry
    ) {
        registry.addMapping("/**")
                .allowedOrigins(frontendUrl)
                .allowedMethods(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE"
                );
    }
}