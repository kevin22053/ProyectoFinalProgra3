/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure;
import com.mycompany.bibioteca.Usuario;
/**
 *
 * @author kevin
 */
public class MapaUsuarios {
    private static final int TAMANO = 31;

    private NodoHash[] tabla;
    private int size;

    public MapaUsuarios() {
        this.tabla = new NodoHash[TAMANO];
        this.size  = 0;
    }

    private static class NodoHash {
        String   clave;
        Usuario  valor;
        NodoHash siguiente;

        NodoHash(String clave, Usuario valor) {
            this.clave     = clave;
            this.valor     = valor;
            this.siguiente = null;
        }
    }

    private int hash(String clave) {
        int suma = 0;
        for (char c : clave.toCharArray()) suma += c;
        return suma % TAMANO;
    }

    public void insertar(String id, Usuario u) {
        int idx = hash(id);
        NodoHash actual = tabla[idx];
        while (actual != null) {
            if (actual.clave.equals(id)) {
                actual.valor = u;
                return;
            }
            actual = actual.siguiente;
        }
        NodoHash nuevo = new NodoHash(id, u);
        nuevo.siguiente = tabla[idx];
        tabla[idx] = nuevo;
        size++;
    }

    public Usuario buscar(String id) {
        int idx = hash(id);
        NodoHash actual = tabla[idx];
        while (actual != null) {
            if (actual.clave.equals(id)) return actual.valor;
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminar(String id) {
        int idx = hash(id);
        NodoHash actual   = tabla[idx];
        NodoHash anterior = null;
        while (actual != null) {
            if (actual.clave.equals(id)) {
                if (anterior == null) tabla[idx] = actual.siguiente;
                else anterior.siguiente = actual.siguiente;
                size--;
                return true;
            }
            anterior = actual;
            actual   = actual.siguiente;
        }
        return false;
    }

    public void mostrarTodos() {
        if (size == 0) {
            System.out.println("  No hay usuarios registrados.");
            return;
        }
        for (int i = 0; i < TAMANO; i++) {
            NodoHash actual = tabla[i];
            while (actual != null) {
                System.out.println("  " + actual.valor);
                actual = actual.siguiente;
            }
        }
    }

    public int size()        { return size; }
    public boolean isEmpty() { return size == 0; }
}
