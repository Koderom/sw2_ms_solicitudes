package com.ms.solicitudes.web.dto;

import java.util.Date;

public class SolicitudRequest {
    private String solicitud_id;
    private String paciente_id;
    private Date fecha_creacion;
    private String estado_id;
    private String url_foto_orden;

    public SolicitudRequest() {
    }

    public String getSolicitud_id() {
        return solicitud_id;
    }

    public void setSolicitud_id(String solicitud_id) {
        this.solicitud_id = solicitud_id;
    }

    public String getPaciente_id() {
        return paciente_id;
    }

    public void setPaciente_id(String paciente_id) {
        this.paciente_id = paciente_id;
    }

    public Date getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(Date fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public String getEstado_id() {
        return estado_id;
    }

    public void setEstado_id(String estado_id) {
        this.estado_id = estado_id;
    }

    public String getUrl_foto_orden() {
        return url_foto_orden;
    }

    public void setUrl_foto_orden(String url_foto_orden) {
        this.url_foto_orden = url_foto_orden;
    }
}
