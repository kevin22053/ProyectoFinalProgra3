/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bibioteca;
import com.mycompany.bibioteca.service.BibliotecaService;
import com.mycompany.bibioteca.structure.main.Menu;
/**
 *
 * @author kevin
 */
public class Bibioteca {

    public static void main(String[] args) {
         System.out.println("==============================================");
        System.out.println("  Iniciando Sistema de Biblioteca UMG...     ");
        System.out.println("==============================================");

        BibliotecaService servicio = new BibliotecaService();
        Menu menu = new Menu(servicio);
        menu.iniciar();
    }
}
