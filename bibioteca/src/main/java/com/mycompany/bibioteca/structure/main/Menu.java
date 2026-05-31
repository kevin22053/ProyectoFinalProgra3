/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibioteca.structure.main;
import com.mycompany.bibioteca.*;
import com.mycompany.bibioteca.service.BibliotecaService;
import java.util.Scanner;
/**
 *
 * @author kevin
 */
public class Menu {
    private final BibliotecaService servicio;
    private final Scanner           sc;

    public Menu(BibliotecaService servicio) {
        this.servicio = servicio;
        this.sc       = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opcion: ");
            procesarOpcion(opcion);
        } while (opcion != 0);
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEMA DE GESTION DE BIBLIOTECA UMG  ");
        System.out.println("==========================================");
        System.out.println("  1. Gestion de Libros");
        System.out.println("  2. Gestion de Usuarios");
        System.out.println("  3. Prestamos y Devoluciones");
        System.out.println("  4. Cola de Espera");
        System.out.println("  5. Historial de Acciones");
        System.out.println("  6. Grafo de Relaciones / Recomendaciones");
        System.out.println("  0. Salir");
        System.out.println("==========================================");
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1: menuLibros();   break;
            case 2: menuUsuarios(); break;
            case 3: menuPrestamos(); break;
            case 4: menuColaEspera(); break;
            case 5: servicio.mostrarHistorial(); break;
            case 6: menuGrafo(); break;
            case 0: System.out.println("\n  Hasta luego! Sistema cerrado."); break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private void menuLibros() {
        System.out.println("\n-- Gestion de Libros --");
        System.out.println("  1. Registrar libro");
        System.out.println("  2. Mostrar todos los libros");
        System.out.println("  3. Buscar libro por titulo");
        System.out.println("  4. Eliminar libro");
        System.out.println("  0. Volver");

        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1:
                String isbn      = leerTexto("ISBN: ");
                String titulo    = leerTexto("Titulo: ");
                String autor     = leerTexto("Autor: ");
                String categoria = leerTexto("Categoria: ");
                servicio.registrarLibro(isbn, titulo, autor, categoria);
                break;
            case 2:
                servicio.mostrarLibros();
                break;
            case 3:
                String tBuscar = leerTexto("Titulo a buscar: ");
                Libro l = servicio.buscarLibroPorTitulo(tBuscar);
                if (l != null) System.out.println("  Encontrado: " + l);
                else           System.out.println("  Libro no encontrado.");
                break;
            case 4:
                String tEliminar = leerTexto("Titulo a eliminar: ");
                servicio.eliminarLibro(tEliminar);
                break;
            case 0: break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private void menuUsuarios() {
        System.out.println("\n-- Gestion de Usuarios --");
        System.out.println("  1. Registrar usuario");
        System.out.println("  2. Mostrar todos los usuarios");
        System.out.println("  3. Buscar usuario por ID");
        System.out.println("  0. Volver");

        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1:
                String nombre = leerTexto("Nombre completo: ");
                String carnet = leerTexto("Carnet: ");
                String correo = leerTexto("Correo: ");
                servicio.registrarUsuario(nombre, carnet, correo);
                break;
            case 2:
                servicio.mostrarUsuarios();
                break;
            case 3:
                String id = leerTexto("ID de usuario (ej: USR-001): ");
                Usuario u = servicio.buscarUsuario(id);
                if (u != null) System.out.println("  Encontrado: " + u);
                else           System.out.println("  Usuario no encontrado.");
                break;
            case 0: break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private void menuPrestamos() {
        System.out.println("\n-- Prestamos y Devoluciones --");
        System.out.println("  1. Registrar prestamo");
        System.out.println("  2. Registrar devolucion");
        System.out.println("  3. Mostrar todos los prestamos");
        System.out.println("  0. Volver");

        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1:
                String titulo    = leerTexto("Titulo del libro: ");
                String idUsuario = leerTexto("ID del usuario (ej: USR-001): ");
                servicio.registrarPrestamo(titulo, idUsuario);
                break;
            case 2:
                String tDevolver = leerTexto("Titulo del libro a devolver: ");
                servicio.registrarDevolucion(tDevolver);
                break;
            case 3:
                servicio.mostrarPrestamos();
                break;
            case 0: break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private void menuColaEspera() {
        System.out.println("\n-- Cola de Espera --");
        System.out.println("  1. Ver cola de espera de un libro");
        System.out.println("  2. Agregar usuario a cola de espera");
        System.out.println("  0. Volver");

        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1:
                String cod = leerTexto("Codigo del libro (ej: LIB-001): ");
                servicio.mostrarColaEspera(cod);
                break;
            case 2:
                String codLib    = leerTexto("Codigo del libro: ");
                String idUsuario = leerTexto("ID del usuario: ");
                servicio.agregarColaEspera(codLib, idUsuario);
                break;
            case 0: break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private void menuGrafo() {
        System.out.println("\n-- Grafo de Relaciones --");
        System.out.println("  1. Ver lista de adyacencia del grafo");
        System.out.println("  2. Obtener recomendaciones por titulo");
        System.out.println("  0. Volver");

        int op = leerEntero("Opcion: ");
        switch (op) {
            case 1:
                servicio.mostrarGrafo();
                break;
            case 2:
                String titulo = leerTexto("Titulo del libro de referencia: ");
                servicio.recomendar(titulo);
                break;
            case 0: break;
            default: System.out.println("  Opcion no valida.");
        }
    }

    private String leerTexto(String prompt) {
        System.out.print("  " + prompt);
        return sc.nextLine().trim();
    }

    private int leerEntero(String prompt) {
        System.out.print("  " + prompt);
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
