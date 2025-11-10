package com.ms.solicitudes.web.dto;

import com.ms.solicitudes.models.ExamenSolicitud;

public class ExamenSolicitudRequest {
    private Long solicitudId;
    private Long tipoExamenId;

    public ExamenSolicitudRequest() {
    }

    public Long getSolicitudId() {
        return solicitudId;
    }

    public void setSolicitudId(Long solicitudId) {
        this.solicitudId = solicitudId;
    }

    public Long getTipoExamenId() {
        return tipoExamenId;
    }

    public void setTipoExamenId(Long tipoExamenId) {
        this.tipoExamenId = tipoExamenId;
    }

    public ExamenSolicitud toEntity() {
        ExamenSolicitud examenSolicitud = new ExamenSolicitud();
        return examenSolicitud;
    }
}