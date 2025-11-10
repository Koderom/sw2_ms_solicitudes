package com.ms.solicitudes.web.dto;

import com.ms.solicitudes.models.Paciente;

import java.util.Date;

public class PacienteRequest {
    private String paciente_id;
    private String nombre;
    private String apellido;
    private String correo;
    private String direccion;
    private String telefono;
    private Date fecha_nacimiento;
    public PacienteRequest(){}

    public String getPaciente_id() {
        return paciente_id;
    }

    public void setPaciente_id(String paciente_id) {
        this.paciente_id = paciente_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Date getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(Date fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Paciente toEntity(){
        Paciente paciente = new Paciente();
        paciente.setId(this.paciente_id != null? Long.valueOf(this.paciente_id) : null);
        paciente.setNombre(this.nombre);
        paciente.setApellido(this.apellido);
        paciente.setCorreo(this.correo);
        paciente.setDireccion(this.direccion);
        paciente.setTelefono(this.telefono);
        paciente.setFechaNacimiento(this.fecha_nacimiento);
        return paciente;
    }
}
