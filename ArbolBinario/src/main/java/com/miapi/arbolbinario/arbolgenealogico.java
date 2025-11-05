/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.miapi.arbolbinario;

/**
 *
 * @author Equipo Hollow
 */
public class arbolgenealogico {
    private nodo raiz;

    public void agregarRaiz(familiar f) {
        if (raiz == null) raiz = new nodo(f);
        else System.out.println("La raíz ya existe.");
    }

    public void agregarIzquierdo(nodo padre, familiar f) {
        if (padre.izquierdo == null) padre.izquierdo = new nodo(f);
        else System.out.println("El hijo izquierdo ya existe.");
    }

    public void agregarDerecho(nodo padre, familiar f) {
        if (padre.derecho == null) padre.derecho = new nodo(f);
        else System.out.println("El hijo derecho ya existe.");
    }

    public nodo getRaiz() {
        return raiz;
    }

    public void imprimirInorden(nodo nodo) {
        if (nodo != null) {
            imprimirInorden(nodo.izquierdo);
            System.out.println(nodo.dato);
            imprimirInorden(nodo.derecho);
        }
    }

    public boolean buscar(String nombre) {
        return buscarRec(raiz, nombre);
    }

    private boolean buscarRec(nodo nodo, String nombre) {
        if (nodo == null) return false;
        if (nodo.dato.getNombre().equalsIgnoreCase(nombre)) return true;
        return buscarRec(nodo.izquierdo, nombre) || buscarRec(nodo.derecho, nombre);
    }
}
