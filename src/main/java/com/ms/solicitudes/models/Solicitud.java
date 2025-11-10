package com.ms.solicitudes.models;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Solicitud extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "url_foto_orden")
    private String urlFotoOrden;
    private String recomendacion;
    @Column(name = "fecha_asistencia")
    private Date fechaAsistencia;
    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
    @ManyToOne
    @JoinColumn(name = "estado_solicitud_id")
    private EstadoSolicitud estadoSolicitud;
    @OneToMany(mappedBy = "solicitud")
    private List<Resultado> resultados;
    @OneToMany(mappedBy = "solicitud")
    private List<ExamenSolicitud> examenSolicitudList;

    public Solicitud() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrlFotoOrden() {
        return urlFotoOrden;
    }

    public void setUrlFotoOrden(String urlFotoOrden) {
        this.urlFotoOrden = urlFotoOrden;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public EstadoSolicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public void setEstadoSolicitud(EstadoSolicitud estadoSolicitud) {
        this.estadoSolicitud = estadoSolicitud;
    }

    public List<Resultado> getResultados() {
        return resultados;
    }

    public void setResultados(List<Resultado> resultados) {
        this.resultados = resultados;
    }

    public String getRecomendacion() {
        return recomendacion;
    }

    public void setRecomendacion(String recomendacion) {
        this.recomendacion = recomendacion;
    }

    public Date getFechaAsistencia() {
        return fechaAsistencia;
    }

    public void setFechaAsistencia(Date fechaAsistencia) {
        this.fechaAsistencia = fechaAsistencia;
    }

    public List<ExamenSolicitud> getExamenSolicitudList() {
        return examenSolicitudList;
    }

    public void setExamenSolicitudList(List<ExamenSolicitud> examenSolicitudList) {
        this.examenSolicitudList = examenSolicitudList;
    }
}
