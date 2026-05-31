/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca;

/**
 *
 * @author kevin
 */
public class Usuario {
    private String id;
    private String nombre;
    private String carnet;
    private String correo;

    public Usuario(String id, String nombre, String carnet, String correo) {
        this.id     = id;
        this.nombre = nombre;
        this.carnet = carnet;
        this.correo = correo;
    }

    public String getId()     { return id; }
    public String getNombre() { return nombre; }
    public String getCarnet() { return carnet; }
    public String getCorreo() { return correo; }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " | Carnet: " + carnet + " | Correo: " + correo;
    }
}
