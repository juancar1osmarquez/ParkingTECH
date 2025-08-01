package com.udea.talentotech.parkingtech.api.saludo;

public class Usuarios {

    //Atributos
    private String id;
    private String cedula;
    private String nombre;
    private String correo;
    private String usuario;
    private String contrasena;

    //Constructor
    public Usuarios (String id, String cedula, String nombre, String correo, String usuario, String contrasena){
        this.id = id;
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    //Getter&Setter
    public String getId() {
        return id;
    } public void setId(String id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    } public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    } public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    } public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getUsuario() {
        return usuario;
    } public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    } public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}