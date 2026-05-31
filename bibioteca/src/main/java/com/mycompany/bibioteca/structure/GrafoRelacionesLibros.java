/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.bibioteca.structure;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
/**
 *
 * @author kevin
 */
public class GrafoRelacionesLibros {
    private Map<String, List<String>> adyacencia;

    public GrafoRelacionesLibros() {
        this.adyacencia = new HashMap<>();
    }

    public void agregarNodo(String nodo) {
        adyacencia.putIfAbsent(nodo, new ArrayList<>());
    }

    public void agregarArista(String a, String b) {
        agregarNodo(a);
        agregarNodo(b);
        if (!adyacencia.get(a).contains(b)) adyacencia.get(a).add(b);
        if (!adyacencia.get(b).contains(a)) adyacencia.get(b).add(a);
    }

    public List<String> recomendarBFS(String inicio) {
        List<String>  resultado = new ArrayList<>();
        Set<String>   visitados = new HashSet<>();
        Queue<String> cola      = new LinkedList<>();

        if (!adyacencia.containsKey(inicio)) {
            System.out.println("  El nodo '" + inicio + "' no existe en el grafo.");
            return resultado;
        }

        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            if (!actual.equals(inicio)) resultado.add(actual);
            for (String vecino : adyacencia.get(actual)) {
                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
        return resultado;
    }

    public void imprimir() {
        if (adyacencia.isEmpty()) {
            System.out.println("  El grafo esta vacio.");
            return;
        }
        System.out.println("  === Relaciones en el grafo ===");
        for (Map.Entry<String, List<String>> entry : adyacencia.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public boolean contieneNodo(String nodo) {
        return adyacencia.containsKey(nodo);
    }

    public boolean isEmpty() { return adyacencia.isEmpty(); }
}
