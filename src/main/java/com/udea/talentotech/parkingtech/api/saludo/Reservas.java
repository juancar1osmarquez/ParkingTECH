package com.udea.talentotech.parkingtech.api.saludo;

public class Reservas {

    //Atributos
    private String id;
    private String inicio;
    private String final;
    private String idUsario;
    private String idVehiculo;
    private String idParqueadero;

    //Constructor
    public Reservas (String id, String inicio, String final, String idUsuario, String idVehiculo, String idParqueadero){
        this.id = id;
        this.inicio = inicio;
        this.final = final;
        this.idUsuario = idUsuario;
        this.idVehiculo = idVehiculo;
        this.idParqueadero = idParqueadero;
    }

    //Getter&Setter
    
    public String getId() {
        return id;
    } public void setId(String id) {
        this.id = id;
    }

    public String getInicio() {
        return inicio;
    } public void setInicio(String inicio) {
        this.inicio = inicio;
    }

    public String getIdUsario() {
        return idUsario;
    } public void setIdUsario(String idUsario) {
        this.idUsario = idUsario;
    }

    public String getIdVehiculo() {
        return idVehiculo;
    } public void setIdVehiculo(String idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getIdParqueadero() {
        return idParqueadero;
    } public void setIdParqueadero(String idParqueadero) {
        this.idParqueadero = idParqueadero;
    }
}