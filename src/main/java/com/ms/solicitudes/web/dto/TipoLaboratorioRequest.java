package com.ms.solicitudes.web.dto;

import com.ms.solicitudes.models.TipoLaboratorio;

public class TipoLaboratorioRequest {
    private String descripcion;
    private Boolean estado;

    public TipoLaboratorioRequest() {
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public TipoLaboratorio toEntity() {
        TipoLaboratorio tipoLaboratorio = new TipoLaboratorio();
        tipoLaboratorio.setDescripcion(this.descripcion);
        tipoLaboratorio.setEstado(this.estado);
        return tipoLaboratorio;
    }
}