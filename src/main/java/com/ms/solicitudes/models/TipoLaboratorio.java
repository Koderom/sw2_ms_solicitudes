package com.ms.solicitudes.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class TipoLaboratorio extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descripcion;
    private Boolean estado;
    @OneToMany(mappedBy = "tipoLaboratorio")
    private List<TipoExamen> tipoExamenList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public List<TipoExamen> getTipoExamenList() {
        return tipoExamenList;
    }

    public void setTipoExamenList(List<TipoExamen> tipoExamenList) {
        this.tipoExamenList = tipoExamenList;
    }

}

