package com.example.practica3;

import javafx.scene.paint.Color;

import java.util.ArrayList;
/*
* mueve personas entre estaciones
*consulta cuántas hay
*registra estadísticas
* */
public class Tablero {
    private Estacion[] estaciones;
    private ArrayList<ArrayList<Integer>> historialMovido = new ArrayList<>();
    private ArrayList<ArrayList<Integer>> historialCapacidad = new ArrayList<>();
    private ArrayList<Integer> historialThroughput = new ArrayList<>();
    private ArrayList<Integer> historialNumSistema = new ArrayList<>();
    public Tablero() {
        estaciones = new Estacion[10];
        for (int i = 0; i < 10; i++) {
            historialMovido.add(new ArrayList<>());
            historialCapacidad.add(new ArrayList<>());
        }
        for (int i = 0; i < 10; i++) {
            estaciones[i] = new Estacion();
        }
    }
    public void inicializarFichas() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 4; j++) {
                estaciones[i].agregarFicha(new Ficha(Color.LIGHTGRAY));
            }
        }
    }
    public void ejecutarTurnoCompleto(int[] dados) {

        int[] disponibles = new int[10]; //guardar cuantas fichas hay en cada estacion antes de empezar
        for (int i = 0; i < 10; i++) {
            disponibles[i] = estaciones[i].getCantidad();
        }//solo se pueden mover las fichas que ya estaban ahí al iniciar el turno
        int procesadosSalida = 0;
        // Entrada
        for (int i = 0; i < dados[0]; i++) {
            estaciones[0].agregarFicha(new Ficha(Color.DODGERBLUE));
        }//dados[0]) indica cuantas personas nuevas llegan a la primera fila
        // se crea las personas y se meten a la Cola de la estaciones[0] osea la primer estacion
        historialMovido.get(0).add(dados[0]);      // lo que entró
        historialCapacidad.get(0).add(dados[0]);   // dado


        // para mover de la 8 a la 9 y de la 7 a la 8 etc
        for (int i = 9; i > 0; i--) {//recorre de atrás hacia adelante
//para abrir espacio en las estaciones siguientes antes de recibir fichas de las anteriores
            int capacidad = dados[i];// cuantas personas puede recibir la estacion
            int disponiblesOrigen = disponibles[i - 1];//cuantas personas estan disponibles
            int cantidadAMover = Math.min(capacidad, disponiblesOrigen);// las que si se pasan
// i es la estacion de destino y se hace el -1 para la estacion de origen
            // guardar datos para las graficas
            historialMovido.get(i).add(cantidadAMover);
            historialCapacidad.get(i).add(capacidad);

// saca la ficha de la cola y la inserta en la siguiente
            for (int j = 0; j < cantidadAMover; j++) {//Se ejecuta tantas veces como fichas se van a mover
                Ficha f = estaciones[i - 1].sacarFicha();//asca la ficha que está al inicio de la cola de la estación anterior
                // y la inserta al final de la cola de la estación actual, una por una
                if (f != null) estaciones[i].agregarFicha(f);// la mete a la estacion actual
            }

            if (i == 9) {
                procesadosSalida = cantidadAMover;//Si estamos en la última estación, guardamos cuántas fichas salieron
            }
        }

        historialThroughput.add(procesadosSalida);//cuántas fichas completaron el proceso del turno
        int totalSistema = 0;
        for (int i = 0; i < 9; i++) {
            totalSistema += estaciones[i].getCantidad();// suma las personas que estan el las colas en espera
        }
        historialNumSistema.add(totalSistema);// agrega al historial numero en el sistema
    }
    public ArrayList<Integer> getHistorialThroughput() {
        return historialThroughput;
    }
    public ArrayList<Integer> getHistorialMovidoEstacion(int i) {
        return historialMovido.get(i);
    }

    public ArrayList<Integer> getHistorialCapacidadEstacion(int i) {
        return historialCapacidad.get(i);
    }
    public ArrayList<Integer> getHistorialNumSistema() {
        return historialNumSistema;
    }
    public Estacion getEstacion(int i) { return estaciones[i]; }
}