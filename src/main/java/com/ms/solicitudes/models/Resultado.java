package com.ms.solicitudes.models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Resultado extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "fecha_publicacion")
    private Date fechaPublicacion;
    @ManyToOne
    @JoinColumn(name = "solicitud_id")
    private Solicitud solicitud;
    @Column(name = "url_pdf_resultado")
    private String urlPdfResultado;

    public Resultado() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Solicitud getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Solicitud solicitud) {
        this.solicitud = solicitud;
    }

    public String getUrlPdfResultado() {
        return urlPdfResultado;
    }

    public void setUrlPdfResultado(String urlPdfResultado) {
        this.urlPdfResultado = urlPdfResultado;
    }

    public Date getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(Date fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

}
