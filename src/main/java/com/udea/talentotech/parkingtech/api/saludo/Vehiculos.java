package com.udea.talentotech.parkingtech.api.saludo;

public class Vehiculos  { 

    //Atributos
    private String id;
    private String placa;
    private String tipo;
    private String idUsuario;

    //Constructor
    public Vehiculos (String id, String placa, String tipo, String idUsuario){
        this.id = id;
        this.placa = placa;
        this.tipo = tipo;
        this.idUsuario = idUsuario;
    }

    //Getter&Setter
    public String getId() {
        return id;
    } public void setId(String id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    } public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getTipo() {
        return tipo;
    } public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getIdUsuario() {
        return idUsuario;
    } public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }
}