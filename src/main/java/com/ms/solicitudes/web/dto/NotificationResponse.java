package com.ms.solicitudes.web.dto;

public record NotificationResponse(
        Boolean success,
        String message,
        String timestamp
) {}