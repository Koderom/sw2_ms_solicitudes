package com.ms.solicitudes.web.dto;

import java.util.List;

public record NotificacionPushInput(
        List<String> tokens,
        String title,
        String body,
        NotificationDataInput data
) {}
