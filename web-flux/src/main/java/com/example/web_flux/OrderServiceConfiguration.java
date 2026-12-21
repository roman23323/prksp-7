package com.example.web_flux;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class OrderServiceConfiguration {
    @Bean
    public WebClient orderWebClient() {
        return WebClient.builder()
                    .baseUrl("http://localhost:8081")
                    .build();
    }
}
