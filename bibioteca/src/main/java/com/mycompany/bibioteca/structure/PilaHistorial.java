/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure;

/**
 *
 * @author kevin
 */
public class PilaHistorial {
    private Nodo<String> tope;
    private int size;
    private static final int MAX_HISTORIAL = 50;

    public PilaHistorial() {
        this.tope = null;
        this.size = 0;
    }

    public void push(String accion) {
        if (size >= MAX_HISTORIAL) return;
        Nodo<String> nuevo = new Nodo<>(accion);
        nuevo.siguiente = tope;
        tope = nuevo;
        size++;
    }

    public String pop() {
        if (isEmpty()) throw new IllegalStateException("Historial vacio.");
        String valor = tope.dato;
        tope = tope.siguiente;
        size--;
        return valor;
    }

    public String peek() {
        if (isEmpty()) throw new IllegalStateException("Historial vacio.");
        return tope.dato;
    }

    public boolean isEmpty() { return size == 0; }
    public int size()        { return size; }

    public void mostrar(int n) {
        if (isEmpty()) {
            System.out.println("  Historial vacio.");
            return;
        }
        Nodo<String> actual = tope;
        int count = 0;
        System.out.println("  === Historial de acciones (mas reciente primero) ===");
        while (actual != null && count < n) {
            System.out.println("  " + (count + 1) + ". " + actual.dato);
            actual = actual.siguiente;
            count++;
        }
    }
}
