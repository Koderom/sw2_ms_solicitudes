package com.ms.solicitudes.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class TipoExamen extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descripcion;
    private Boolean estado;
    @ManyToOne
    @JoinColumn(name = "tipo_laboratorio_id")
    @JsonBackReference
    private TipoLaboratorio tipoLaboratorio;
    @OneToMany(mappedBy = "tipoExamen")
    @JsonBackReference
    private List<ExamenSolicitud> examenSolicitudList;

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

    public TipoLaboratorio getTipoLaboratorio() {
        return tipoLaboratorio;
    }

    public void setTipoLaboratorio(TipoLaboratorio tipoLaboratorio) {
        this.tipoLaboratorio = tipoLaboratorio;
    }
}
