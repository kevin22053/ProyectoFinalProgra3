/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.service;
import com.mycompany.bibioteca.*;
import com.mycompany.bibioteca.structure.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
/**
 *
 * @author kevin
 */
public class BibliotecaService {
    private final MapaUsuarios           mapaUsuarios;
    private final ArbolLibrosBST         arbolLibros;
    private final ListaEnlazadaPrestamos listaPrestamos;
    private final PilaHistorial          historial;
    private final GrafoRelacionesLibros  grafo;
    private final Map<String, ColaEspera> colasEspera;

    private int contadorPrestamo = 1;
    private int contadorUsuario  = 4;
    private int contadorLibro    = 6;

    public BibliotecaService() {
        this.mapaUsuarios   = new MapaUsuarios();
        this.arbolLibros    = new ArbolLibrosBST();
        this.listaPrestamos = new ListaEnlazadaPrestamos();
        this.historial      = new PilaHistorial();
        this.grafo          = new GrafoRelacionesLibros();
        this.colasEspera    = new HashMap<>();
        cargarDatosDemostracion();
    }

    // LIBROS


    public void registrarLibro(String isbn, String titulo, String autor, String categoria) {
        String codigo = "LIB-" + String.format("%03d", contadorLibro++);
        Libro  libro  = new Libro(codigo, isbn, titulo, autor, categoria);
        arbolLibros.insertar(libro);
        grafo.agregarArista(titulo, autor);
        grafo.agregarArista(titulo, categoria);
        historial.push("[LIBRO] Registrado: " + titulo + " (" + codigo + ")");
        System.out.println("  Libro registrado con codigo: " + codigo);
    }

    public void mostrarLibros() {
        arbolLibros.inOrder();
    }

    public Libro buscarLibroPorTitulo(String titulo) {
        Libro l = arbolLibros.buscarPorTitulo(titulo);
        historial.push("[BUSQUEDA] Libro por titulo: " + titulo +
                       (l != null ? " - Encontrado" : " - No encontrado"));
        return l;
    }

    public void eliminarLibro(String titulo) {
        Libro l = arbolLibros.buscarPorTitulo(titulo);
        if (l == null) {
            System.out.println("  Libro no encontrado: " + titulo);
            return;
        }
        arbolLibros.eliminar(titulo);
        historial.push("[LIBRO] Eliminado: " + titulo);
        System.out.println("  Libro eliminado: " + titulo);
    }


    // USUARIOS


    public void registrarUsuario(String nombre, String carnet, String correo) {
        String  id      = "USR-" + String.format("%03d", contadorUsuario++);
        Usuario usuario = new Usuario(id, nombre, carnet, correo);
        mapaUsuarios.insertar(id, usuario);
        historial.push("[USUARIO] Registrado: " + nombre + " (" + id + ")");
        System.out.println("  Usuario registrado con ID: " + id);
    }

    public void mostrarUsuarios() {
        mapaUsuarios.mostrarTodos();
    }

    public Usuario buscarUsuario(String id) {
        Usuario u = mapaUsuarios.buscar(id);
        historial.push("[BUSQUEDA] Usuario: " + id +
                       (u != null ? " - " + u.getNombre() : " - No encontrado"));
        return u;
    }


    // PRESTAMOS Y DEVOLUCIONES


    public void registrarPrestamo(String tituloLibro, String idUsuario) {
        Libro   libro   = arbolLibros.buscarPorTitulo(tituloLibro);
        Usuario usuario = mapaUsuarios.buscar(idUsuario);

        if (libro == null) {
            System.out.println("  Libro no encontrado: " + tituloLibro);
            return;
        }
        if (usuario == null) {
            System.out.println("  Usuario no encontrado: " + idUsuario);
            return;
        }
        if (!libro.isDisponible()) {
            System.out.println("  Libro no disponible. Deseas entrar a la cola de espera? (s/n)");
            Scanner sc = new Scanner(System.in);
            String resp = sc.nextLine().trim().toLowerCase();
            if (resp.equals("s")) {
                agregarColaEspera(libro.getCodigo(), idUsuario);
            }
            return;
        }

        String   idPrestamo = "PRE-" + String.format("%03d", contadorPrestamo++);
        Prestamo prestamo   = new Prestamo(idPrestamo, libro.getCodigo(), idUsuario);
        listaPrestamos.agregar(prestamo);
        libro.setDisponible(false);
        historial.push("[PRESTAMO] " + idPrestamo + ": " + tituloLibro + " - " + usuario.getNombre());
        System.out.println("  Prestamo registrado: " + idPrestamo);
    }

    public void registrarDevolucion(String tituloLibro) {
        Libro libro = arbolLibros.buscarPorTitulo(tituloLibro);
        if (libro == null) {
            System.out.println("  Libro no encontrado: " + tituloLibro);
            return;
        }
        Prestamo prestamo = listaPrestamos.buscarActivoPorLibro(libro.getCodigo());
        if (prestamo == null) {
            System.out.println("  No hay prestamo activo para ese libro.");
            return;
        }
        prestamo.devolver();
        libro.setDisponible(true);
        historial.push("[DEVOLUCION] Libro: " + tituloLibro + " devuelto");
        System.out.println("  Devolucion registrada para: " + tituloLibro);

        ColaEspera cola = colasEspera.get(libro.getCodigo());
        if (cola != null && !cola.isEmpty()) {
            String siguiente = cola.desencolar();
            Usuario u = mapaUsuarios.buscar(siguiente);
            String nombre = u != null ? u.getNombre() : siguiente;
            System.out.println("  Notificacion: El libro esta disponible para " + nombre + " (ID: " + siguiente + ")");
            historial.push("[COLA] Notificado: " + nombre + " puede recoger " + tituloLibro);
        }
    }

    public void mostrarPrestamos() {
        listaPrestamos.mostrarTodos();
    }

    // COLA DE ESPERA


    public void agregarColaEspera(String codigoLibro, String idUsuario) {
        colasEspera.putIfAbsent(codigoLibro, new ColaEspera());
        colasEspera.get(codigoLibro).encolar(idUsuario);
        historial.push("[COLA] Usuario " + idUsuario + " en espera de " + codigoLibro);
        System.out.println("  Usuario añadido a la cola de espera del libro " + codigoLibro);
    }

    public void mostrarColaEspera(String codigoLibro) {
        ColaEspera cola = colasEspera.get(codigoLibro);
        if (cola == null || cola.isEmpty()) {
            System.out.println("  No hay usuarios en espera para el libro " + codigoLibro);
            return;
        }
        System.out.println("  Cola de espera para " + codigoLibro + ":");
        cola.mostrar();
    }

    // HISTORIAL

    public void mostrarHistorial() {
        historial.mostrar(20);
    }

    // GRAFO


    public void mostrarGrafo() {
        grafo.imprimir();
    }

    public void recomendar(String tituloLibro) {
        List<String> recomendaciones = grafo.recomendarBFS(tituloLibro);
        if (recomendaciones.isEmpty()) {
            System.out.println("  No se encontraron recomendaciones para: " + tituloLibro);
            return;
        }
        System.out.println("  === Recomendaciones relacionadas con '" + tituloLibro + "' ===");
        for (String r : recomendaciones) {
            System.out.println("    - " + r);
        }
    }

    // DATOS DE DEMOSTRACION


    private void cargarDatosDemostracion() {
        mapaUsuarios.insertar("USR-001", new Usuario("USR-001", "Ana Garcia",   "202300001", "ana@umg.edu.gt"));
        mapaUsuarios.insertar("USR-002", new Usuario("USR-002", "Luis Perez",   "202300002", "luis@umg.edu.gt"));
        mapaUsuarios.insertar("USR-003", new Usuario("USR-003", "Marta Lopez",  "202300003", "marta@umg.edu.gt"));

        Libro l1 = new Libro("LIB-001", "978-0-13-110362-7", "El arte de programar",       "Donald Knuth",     "Algoritmia");
        Libro l2 = new Libro("LIB-002", "978-0-596-51774-8", "Clean Code",                 "Robert C. Martin", "Ingenieria");
        Libro l3 = new Libro("LIB-003", "978-0-201-63361-0", "Design Patterns",            "GoF",              "Ingenieria");
        Libro l4 = new Libro("LIB-004", "978-0-13-468599-1", "Introduction to Algorithms", "CLRS",             "Algoritmia");
        Libro l5 = new Libro("LIB-005", "978-0-07-352332-9", "Sistemas Operativos",        "Silberschatz",     "Sistemas");
        arbolLibros.insertar(l1);
        arbolLibros.insertar(l2);
        arbolLibros.insertar(l3);
        arbolLibros.insertar(l4);
        arbolLibros.insertar(l5);

        grafo.agregarArista("Clean Code",               "Robert C. Martin");
        grafo.agregarArista("Clean Code",               "Ingenieria");
        grafo.agregarArista("Design Patterns",          "GoF");
        grafo.agregarArista("Design Patterns",          "Ingenieria");
        grafo.agregarArista("El arte de programar",     "Donald Knuth");
        grafo.agregarArista("El arte de programar",     "Algoritmia");
        grafo.agregarArista("Introduccion a Algoritmos","CLRS");
        grafo.agregarArista("Introduccion a Algoritmos","Algoritmia");
        grafo.agregarArista("Sistemas Operativos",      "Silberschatz");
        grafo.agregarArista("Sistemas Operativos",      "Sistemas");
        grafo.agregarArista("Clean Code",               "Design Patterns");
        grafo.agregarArista("El arte de programar",     "Introduccion a Algoritmos");

        historial.push("[SISTEMA] Datos de demostracion cargados");
    }
}
