/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.miapi.arbolbinario;

import java.util.Scanner;

/**
 *
 * @author Equipo Hollow
 */
public class ArbolBinario {

    public static void main(String[] args) {
        arbolgenealogico arbol = new arbolgenealogico();
        Scanner sc = new Scanner(System.in);

        familiar abuelo = new familiar("Manuel", 82, "Maestro", true, "Sonora");
        arbol.agregarRaiz(abuelo);

        familiar padre = new familiar("Manuel", 55, "Ingeniero", false, "Sonora");
        familiar tio = new familiar("Francisco", 50, "Maestro", false, "Sonora");
        arbol.agregarIzquierdo(arbol.getRaiz(), padre);
        arbol.agregarDerecho(arbol.getRaiz(), tio);

        familiar hijo1 = new familiar("Daniel", 25, "Estudiante", false, "Navojoa");
        familiar hijo2 = new familiar("Manuel", 28, "Estudiante", false, "Navojoa");
        arbol.agregarIzquierdo(arbol.getRaiz().izquierdo, hijo1);
        arbol.agregarDerecho(arbol.getRaiz().izquierdo, hijo2);

        System.out.println("Arbol genealogico (recorrido inorden):");
        arbol.imprimirInorden(arbol.getRaiz());

        System.out.print("\nBuscar familiar por nombre: ");
        String nombre = sc.nextLine();

        if (arbol.buscar(nombre)) 
            System.out.println(nombre + " se encuentra en el arbol genealogico.");
        else 
            System.out.println(nombre + " no esta en el arbol genealogico.");
    }
}
