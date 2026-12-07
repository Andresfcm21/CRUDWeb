package com.crudweb.model;

import java.time.LocalDateTime;

public class AuthUsuario {

    private long idUsuario;
    private String correo;
    private String clave;
    private LocalDateTime  fechaCreacion;

    public AuthUsuario() {}

    public AuthUsuario(long idUsuario, String correo, String clave, LocalDateTime fechaCreacion) {
        this.idUsuario = idUsuario;
        this.correo = correo;
        this.clave = clave;
        this.fechaCreacion = fechaCreacion;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public String getClave() {
        return clave;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    //setters

    public void setIdUsuario(long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public void setCorreo(String correo){
        this.correo = correo;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}


