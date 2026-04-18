package com.example.practica3;

import java.util.ArrayList;

public class Estacion {
    private Cola<Ficha> cola;          // logica
    private ArrayList<Ficha> lista;    // visualización

    public Estacion() {
        cola = new Cola<>();
        lista = new ArrayList<>();
    }

    public void agregarFicha(Ficha f) {
        cola.insertar(f);   // cola real
        lista.add(f);       // visual
    }

    public Ficha sacarFicha() {
        if (cola.estaVacia()) return null;
        cola.eliminar();        // quitar de cola
        return lista.remove(0); // quitar de lista visual
    }

    public int getCantidad() {
        return lista.size();
    }

    public Ficha obtenerFichaVisual(int index) {
        if (index >= 0 && index < lista.size()) {
            return lista.get(index);
        }
        return null;
    }
}