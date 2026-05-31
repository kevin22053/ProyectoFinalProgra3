/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure;

/**
 *
 * @author kevin
 */
public class ColaEspera {
    private Nodo<String> frente;
    private Nodo<String> final_;
    private int size;

    public ColaEspera() {
        this.frente = null;
        this.final_ = null;
        this.size   = 0;
    }

    public void encolar(String idUsuario) {
        Nodo<String> nuevo = new Nodo<>(idUsuario);
        if (size == 0) {
            frente = nuevo;
            final_ = nuevo;
        } else {
            final_.siguiente = nuevo;
            final_ = nuevo;
        }
        size++;
    }

    public String desencolar() {
        if (isEmpty()) throw new IllegalStateException("Cola de espera vacia.");
        String valor = frente.dato;
        frente = frente.siguiente;
        if (frente == null) final_ = null;
        size--;
        return valor;
    }

    public String verFrente() {
        if (isEmpty()) return null;
        return frente.dato;
    }

    public boolean isEmpty() { return size == 0; }
    public int size()        { return size; }

    public void mostrar() {
        if (isEmpty()) {
            System.out.println("    Cola vacia.");
            return;
        }
        Nodo<String> actual = frente;
        int pos = 1;
        while (actual != null) {
            System.out.println("    " + pos++ + ". Usuario ID: " + actual.dato);
            actual = actual.siguiente;
        }
    }
}
