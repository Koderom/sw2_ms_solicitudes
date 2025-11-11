package com.ms.solicitudes.web.dto;

public record NotificationDataInput(
        String solicitudId,
        String tipo,
        String prioridad
) {}
