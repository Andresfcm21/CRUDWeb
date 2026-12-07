package com.crudweb.model;


public class Cliente {


    private long idCliente;
    private long idUsuario;
    private String tipoDocumentoIdentidad;
    private String numeroDocumentoIdentidad;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correoContacto;


    public Cliente(){}

    public Cliente(long idCliente, long idUsuario, String tipoDocumentoIdentidad,
            String numeroDocumentoIdentidad, String nombres, String apellidos,
            String telefono, String correoContacto){
        this.idCliente = idCliente;
        this.idUsuario = idUsuario;
        this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;
        this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correoContacto = correoContacto;

    }

    /* getters methods*/

    public long getIdCliente() {
        return idCliente;
    }

    public long getIdUsuario() {
        return idUsuario;
    }

    public String  getTipoDocumentoIdentidad(){
        return tipoDocumentoIdentidad;
        
    }

    public String getNumeroDocumentoIdentidad() {
        return numeroDocumentoIdentidad;
    }

    public String getNombres() {
        return nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }
    
    public String getCorreoContacto() {
        return correoContacto;
    }

    /* setters methods*/

    public void setIdCliente(long idCliente) {this.idCliente = idCliente;}
    public void setIdUsuario(long idUsuario) {this.idUsuario = idUsuario;}
    public void setTipoDocumentoIdentidad(String tipoDocumentoIdentidad) {this.tipoDocumentoIdentidad = tipoDocumentoIdentidad;}
    public void setNumeroDocumentoIdentidad(String numeroDocumentoIdentidad) {this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;}
    public void setNombres(String nombres) {this.nombres = nombres;}
    public void setApellidos(String apellidos) {this.apellidos = apellidos;}
    public void setTelefono(String telefono) {this.telefono = telefono;}
    public void setCorreoContacto(String correoContacto) {this.correoContacto = correoContacto;}

}