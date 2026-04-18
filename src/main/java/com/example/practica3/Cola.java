package com.example.practica3;

public class Cola<T> {

    private T[] cola;
    private int inicio;
    private int fin;

    public Cola() {
        cola = (T[]) new Object[10];
        inicio = -1;
        fin = -1;
    }
    public int tamaño() {
        if (inicio == -1) return 0;
        return fin - inicio + 1;
    }
    public Cola(int capacidad) {
        cola = (T[]) new Object[capacidad];
        inicio = -1;
        fin = -1;
    }
    public boolean estaVacia() {
        return inicio == -1;
    }
    public void insertar(T dato) {
        if (fin == cola.length - 1) {// si llego al limite
            System.out.println("Desbordamiento");
            return;
        }

        if (inicio == -1) { // si está vacía
            inicio = 0;// marca que hay algo para sacar
        }

        fin++;// guarda el dato en esa posicion
        cola[fin] = dato;
    }

    public T eliminar() {
        if (inicio == -1) {// no hay nada que sacar
            System.out.println("Subdesbordamiento");
            return null;
        }

        T dato = cola[inicio];// guarda el dato en la cola

        if (inicio == fin) { // solo había un elemento
            inicio = -1;
            fin = -1;
        } else {
            inicio++;
        }

        return dato;
    }
}
