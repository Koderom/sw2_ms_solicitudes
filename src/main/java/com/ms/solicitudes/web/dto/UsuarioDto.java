package com.ms.solicitudes.web.dto;

public record UsuarioDto(
        String _id,
        String nombreUsuario,
        String tokenFcm,
        Boolean activo,
        RolDto rol,
        String idPaciente
) {}