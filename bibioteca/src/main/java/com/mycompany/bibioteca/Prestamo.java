/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca;
import java.time.LocalDate;
/**
 *
 * @author kevin
 */
public class Prestamo {
    private String id;
    private String codigoLibro;
    private String idUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(String id, String codigoLibro, String idUsuario) {
        this.id              = id;
        this.codigoLibro     = codigoLibro;
        this.idUsuario       = idUsuario;
        this.fechaPrestamo   = LocalDate.now();
        this.fechaDevolucion = null;
        this.activo          = true;
    }

    public String getId()                    { return id; }
    public String getCodigoLibro()           { return codigoLibro; }
    public String getIdUsuario()             { return idUsuario; }
    public LocalDate getFechaPrestamo()      { return fechaPrestamo; }
    public LocalDate getFechaDevolucion()    { return fechaDevolucion; }
    public boolean isActivo()                { return activo; }

    public void devolver() {
        this.activo          = false;
        this.fechaDevolucion = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Prestamo[" + id + "] Libro:" + codigoLibro +
               " Usuario:" + idUsuario +
               " Fecha:" + fechaPrestamo +
               (activo ? " ACTIVO" : " Devuelto:" + fechaDevolucion);
    }
}
