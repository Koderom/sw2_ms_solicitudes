package com.ms.solicitudes.web.dto;

import com.ms.solicitudes.models.TipoExamen;
import java.util.Date;

public class TipoExamenRequest {
    private String descripcion;
    private Boolean estado;
    private Long tipoLaboratorioId;

    public TipoExamenRequest() {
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

    public Long getTipoLaboratorioId() {
        return tipoLaboratorioId;
    }

    public void setTipoLaboratorioId(Long tipoLaboratorioId) {
        this.tipoLaboratorioId = tipoLaboratorioId;
    }

    public TipoExamen toEntity() {
        TipoExamen tipoExamen = new TipoExamen();
        tipoExamen.setDescripcion(this.descripcion);
        tipoExamen.setEstado(this.estado);
        return tipoExamen;
    }
}