package com.ms.solicitudes.models.entity;

public class Usuario {
    private Long id;
    private String tockenFCM;
    private String telefono;
    public Usuario(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTockenFCM() {
        return tockenFCM;
    }

    public void setTockenFCM(String tockenFCM) {
        this.tockenFCM = tockenFCM;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
