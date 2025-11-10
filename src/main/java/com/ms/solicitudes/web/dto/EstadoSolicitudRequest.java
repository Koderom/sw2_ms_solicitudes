package com.ms.solicitudes.web.dto;

public class EstadoSolicitudRequest {
    private String id;
    private String descripcion;

    public EstadoSolicitudRequest(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
