package com.ms.solicitudes.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.client.HttpGraphQlClient;
import org.springframework.graphql.client.GraphQlClient;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class GraphQlConfig {

    // 1. Inyecta la URL desde application.properties
    @Value("${spring.graphql.client.url}")
    private String graphqlUrl;

    /**
     * Define manualmente el bean de GraphQlClient.
     * Esto sobreescribe (o provee) el bean que Spring no pudo crear.
     */
    @Bean
    public GraphQlClient graphQlClient() {

        // 2. Crea un WebClient base
        WebClient webClient = WebClient.builder()
                .baseUrl(graphqlUrl)
                // Aquí podrías añadir headers por defecto, etc.
                // .defaultHeader("Authorization", "Bearer MI_TOKEN")
                .build();

        // 3. Crea el GraphQlClient usando ese WebClient
        return HttpGraphQlClient.builder(webClient).build();
    }
}
