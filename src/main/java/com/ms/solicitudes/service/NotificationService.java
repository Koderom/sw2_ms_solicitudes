package com.ms.solicitudes.service;

import com.ms.solicitudes.web.dto.NotificacionPushInput;
import com.ms.solicitudes.web.dto.NotificationResponse;
import com.ms.solicitudes.web.dto.NotificationDataInput;
import org.springframework.graphql.client.GraphQlClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class NotificationService {
    private final GraphQlClient graphQlClient;
    public NotificationService(GraphQlClient graphQlClient) {
        this.graphQlClient = graphQlClient;
    }

    public Mono<NotificationResponse> sendNotification(NotificacionPushInput input) {
        String mutation = """
            mutation SendNotification($input: NotificacionPushInput!) {
              notificacionPush(input: $input) {
                success
                message
                timestamp
              }
            }
            """;
        return graphQlClient.document(mutation)
                .variable("input", input)
                .retrieve("notificacionPush")
                .toEntity(NotificationResponse.class);
    }
}
