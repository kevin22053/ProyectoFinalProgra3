/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure;
import com.mycompany.bibioteca.Libro;

/**
 *
 * @author kevin
 */
public class ArbolLibrosBST {
    private NodoBST raiz;

    public ArbolLibrosBST() {
        this.raiz = null;
    }

    public void insertar(Libro libro) {
        raiz = insertarRec(raiz, libro);
    }

    private NodoBST insertarRec(NodoBST nodo, Libro libro) {
        if (nodo == null) return new NodoBST(libro);
        int cmp = libro.getTitulo().compareToIgnoreCase(nodo.libro.getTitulo());
        if (cmp < 0) {
            nodo.izquierda = insertarRec(nodo.izquierda, libro);
        } else if (cmp > 0) {
            nodo.derecha = insertarRec(nodo.derecha, libro);
        } else {
            nodo.libro = libro;
        }
        return nodo;
    }

    public Libro buscarPorTitulo(String titulo) {
        return buscarRec(raiz, titulo);
    }

    private Libro buscarRec(NodoBST nodo, String titulo) {
        if (nodo == null) return null;
        int cmp = titulo.compareToIgnoreCase(nodo.libro.getTitulo());
        if (cmp == 0) return nodo.libro;
        if (cmp < 0)  return buscarRec(nodo.izquierda, titulo);
        return buscarRec(nodo.derecha, titulo);
    }

    public void eliminar(String titulo) {
        raiz = eliminarRec(raiz, titulo);
    }

    private NodoBST eliminarRec(NodoBST nodo, String titulo) {
        if (nodo == null) return null;
        int cmp = titulo.compareToIgnoreCase(nodo.libro.getTitulo());
        if (cmp < 0) {
            nodo.izquierda = eliminarRec(nodo.izquierda, titulo);
        } else if (cmp > 0) {
            nodo.derecha = eliminarRec(nodo.derecha, titulo);
        } else {
            if (nodo.izquierda == null) return nodo.derecha;
            if (nodo.derecha   == null) return nodo.izquierda;
            NodoBST sucesor = minimoNodo(nodo.derecha);
            nodo.libro   = sucesor.libro;
            nodo.derecha = eliminarRec(nodo.derecha, sucesor.libro.getTitulo());
        }
        return nodo;
    }

    private NodoBST minimoNodo(NodoBST nodo) {
        while (nodo.izquierda != null) nodo = nodo.izquierda;
        return nodo;
    }

    public void inOrder() {
        if (raiz == null) {
            System.out.println("  El arbol esta vacio.");
            return;
        }
        System.out.println("  === Libros en orden alfabetico (InOrder BST) ===");
        inOrderRec(raiz);
    }

    private void inOrderRec(NodoBST nodo) {
        if (nodo == null) return;
        inOrderRec(nodo.izquierda);
        System.out.println("  " + nodo.libro);
        inOrderRec(nodo.derecha);
    }

    public boolean isEmpty() { return raiz == null; }
}
