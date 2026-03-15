package com.example.demootel;

import io.micrometer.observation.ObservationRegistry;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient(ObservationRegistry observationRegistry) {
        return RestClient.builder()
                .baseUrl("http://localhost:8081")
                .observationRegistry(observationRegistry)
                .build();
    }
}
