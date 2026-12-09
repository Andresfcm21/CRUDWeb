package com.crudweb.model;

import java.time.LocalDateTime;

public class Solicitud {

    private long idSolicitud;
    private long idCliente;
    private String estado;
    private String numeroRadicado;
    private LocalDateTime fechaCreacion;

    public Solicitud() {}

    public Solicitud(long idSolicitud, long idCliente, String estado, String numeroRadicado, LocalDateTime fechaCreacion) {
        this.idSolicitud = idSolicitud;
        this.idCliente = idCliente;
        this.estado = estado;
        this.numeroRadicado = numeroRadicado;
        this.fechaCreacion = fechaCreacion;
    }


    /* Getters */

    public long getIdSolicitud() {
        return idSolicitud;
    }

    public long getIdCliente() {
        return idCliente;
    }

    public String getEstado() {
        return estado;
    }

    public String getNumeroRadicado() {
        return numeroRadicado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    /* Setters  */


    public void setIdSolicitud(long idSolicitud){
        this.idSolicitud = idSolicitud;
    }

    public void setIdCliente(long idCliente){
        this.idCliente = idCliente;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    public void setNumeroRadicado(String numeroRadicado){
        this.numeroRadicado = numeroRadicado;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion){
        this.fechaCreacion = fechaCreacion;
    }
}

