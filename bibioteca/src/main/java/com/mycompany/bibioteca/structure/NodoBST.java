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
public class NodoBST {
        public Libro libro;
    public NodoBST izquierda;
    public NodoBST derecha;

    public NodoBST(Libro libro) {
        this.libro     = libro;
        this.izquierda = null;
        this.derecha   = null;
    }
}
