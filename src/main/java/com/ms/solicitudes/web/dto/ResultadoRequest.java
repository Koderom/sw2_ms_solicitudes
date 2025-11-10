package com.ms.solicitudes.web.dto;

import java.util.Date;

public class ResultadoRequest {
    private String resultado_id;
    private String solicitud_id;
    private String url_pdf_resultado;
    private Date fecha_publicacion;

    public ResultadoRequest(){}

    public String getResultado_id() {
        return resultado_id;
    }

    public void setResultado_id(String resultado_id) {
        this.resultado_id = resultado_id;
    }

    public String getSolicitud_id() {
        return solicitud_id;
    }

    public void setSolicitud_id(String solicitud_id) {
        this.solicitud_id = solicitud_id;
    }

    public String getUrl_pdf_resultado() {
        return url_pdf_resultado;
    }

    public void setUrl_pdf_resultado(String url_pdf_resultado) {
        this.url_pdf_resultado = url_pdf_resultado;
    }

    public Date getFecha_publicacion() {
        return fecha_publicacion;
    }

    public void setFecha_publicacion(Date fecha_publicacion) {
        this.fecha_publicacion = fecha_publicacion;
    }
}
