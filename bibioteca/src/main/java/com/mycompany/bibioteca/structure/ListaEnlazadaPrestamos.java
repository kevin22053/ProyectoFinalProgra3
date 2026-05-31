/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure;
import com.mycompany.bibioteca.Prestamo;
/**
 *
 * @author kevin
 */
public class ListaEnlazadaPrestamos {
    private Nodo<Prestamo> cabeza;
    private int size;

    public ListaEnlazadaPrestamos() {
        this.cabeza = null;
        this.size   = 0;
    }

    public void agregar(Prestamo p) {
        Nodo<Prestamo> nuevo = new Nodo<>(p);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        size++;
    }

    public Prestamo buscarActivoPorLibro(String codigoLibro) {
        Nodo<Prestamo> actual = cabeza;
        while (actual != null) {
            if (actual.dato.getCodigoLibro().equals(codigoLibro) && actual.dato.isActivo()) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public Prestamo buscarPorId(String id) {
        Nodo<Prestamo> actual = cabeza;
        while (actual != null) {
            if (actual.dato.getId().equals(id)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public void mostrarTodos() {
        if (size == 0) {
            System.out.println("  No hay prestamos registrados.");
            return;
        }
        Nodo<Prestamo> actual = cabeza;
        while (actual != null) {
            System.out.println("  " + actual.dato);
            actual = actual.siguiente;
        }
    }

    public int size()        { return size; }
    public boolean isEmpty() { return size == 0; }
}
