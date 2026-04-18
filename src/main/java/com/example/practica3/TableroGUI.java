package com.example.practica3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
public class TableroGUI extends Application {
    private dado miDado = new dado();
    private Text textoRonda;
    private int ronda = 0;
    private final int MAX_RONDAS = 20;
    private Pane root;
    private ImageView[] dadosGraficos = new ImageView[10];
    private ImageView[] personasGraficas = new ImageView[10];
    private int[] valoresDados = new int[10];
    private ImageView botonJuego;
    private String estado = "START";
    private Tablero miTablero;
    private ImageView btnAct, btnRESET, btnNumSystem, btnThroughput;
//posicion de las estaciones
    private double[][] posPersonas = {
            {150, 20}, {350, 20}, {550, 20}, {750, 20},
            {830, 200}, {830, 350},
            {760, 560}, {530, 530}, {335, 550}, {70, 510}
    };
//posicion de los dados
    private double[][] posDados = {
            {150, 150}, {350, 150}, {550, 150}, {750, 150},
            {930, 250}, {940, 430},
            {760, 510}, {535, 510}, {330, 510}, {125, 510}
    };

    @Override
    public void start(Stage stage) {
        root = new Pane();
        root.setStyle("-fx-background-color: #76030f;");
        inicializarComponentes();
        Scene scene = new Scene(root, 1300, 700);
        stage.setTitle("The Dice Game");
        stage.setScene(scene);
        stage.show();
    }

    private void inicializarComponentes() {
        textoRonda = new Text("Ronda: 0");
        textoRonda.setStyle("-fx-fill: white; -fx-font-size: 20px;");
        textoRonda.setLayoutX(1100);
        textoRonda.setLayoutY(370);
        root.getChildren().add(textoRonda);

        // Inicializar Estaciones y Dados
        for (int i = 0; i < 10; i++) {
            personasGraficas[i] = new ImageView(cargarImagen("p" + (i + 1) + ".png"));
            personasGraficas[i].setLayoutX(posPersonas[i][0]);
            personasGraficas[i].setLayoutY(posPersonas[i][1]);
            root.getChildren().add(personasGraficas[i]);

            dadosGraficos[i] = new ImageView(cargarImagen("d1.png"));
            dadosGraficos[i].setFitWidth(50);
            dadosGraficos[i].setFitHeight(50);
            dadosGraficos[i].setLayoutX(posDados[i][0]);
            dadosGraficos[i].setLayoutY(posDados[i][1]);
            root.getChildren().add(dadosGraficos[i]);
        }

        // Boton Start
        botonJuego = new ImageView(cargarImagen("start.png"));
        botonJuego.setLayoutX(1100);
        botonJuego.setLayoutY(580);
        botonJuego.setOnMouseClicked(e -> manejarClick());
        root.getChildren().add(botonJuego);

        // Botones de graficas
        btnAct = new ImageView(cargarImagen("act.png"));
        btnRESET = new ImageView(cargarImagen("RESET.png"));
        btnNumSystem = new ImageView(cargarImagen("numSystem.png"));
        btnThroughput = new ImageView(cargarImagen("throughput.png"));
//tamaño de los botones
        btnAct.setFitWidth(120); btnAct.setFitHeight(40);
        btnRESET.setFitWidth(120); btnRESET.setFitHeight(40);
        btnNumSystem.setFitWidth(120); btnNumSystem.setFitHeight(40);
        btnThroughput.setFitWidth(120); btnThroughput.setFitHeight(40);
//posicion de los botones
        btnAct.setLayoutX(1100); btnAct.setLayoutY(50);
        btnRESET.setLayoutX(1100); btnRESET.setLayoutY(580);
        btnNumSystem.setLayoutX(1100); btnNumSystem.setLayoutY(100);
        btnThroughput.setLayoutX(1100); btnThroughput.setLayoutY(150);

        btnRESET.setVisible(false);

        // Eventos
        btnAct.setOnMouseClicked(e -> Graficas.mostrarGraficaPorEstacion(miTablero));
        btnNumSystem.setOnMouseClicked(e -> Graficas.mostrarGraficaBarras(miTablero.getHistorialNumSistema(), "Número en Sistema"));
        btnThroughput.setOnMouseClicked(e -> Graficas.mostrarGraficaBarras(miTablero.getHistorialThroughput(), "Throughput"));
        btnRESET.setOnMouseClicked(e -> reiniciarJuego());
        root.getChildren().addAll(btnAct, btnRESET, btnNumSystem, btnThroughput);
    }

    private void manejarClick() {
        if (estado.equals("START")) {
            miTablero = new Tablero();
            miTablero.inicializarFichas();
            actualizarGUI();
            botonJuego.setImage(cargarImagen("roll.png"));
            estado = "ROLL";
        } else if (estado.equals("ROLL")) {
            for (int i = 0; i < 10; i++) {
                valoresDados[i] = miDado.lanzar();
                dadosGraficos[i].setImage(cargarImagen("d" + valoresDados[i] + ".png"));
            }
            botonJuego.setImage(cargarImagen("move.png"));
            estado = "MOVE";
        } else if (estado.equals("MOVE")) {
            miTablero.ejecutarTurnoCompleto(valoresDados);
            ronda++;
            textoRonda.setText("Ronda: " + ronda);
            actualizarGUI();
            if (ronda >= MAX_RONDAS) {
                botonJuego.setVisible(false);
                btnRESET.setVisible(true);
                estado = "END";
            } else {
                botonJuego.setImage(cargarImagen("roll.png"));
                estado = "ROLL";
            }
        }
    }

    private void reiniciarJuego() {
        miTablero = new Tablero();
        ronda = 0;
        textoRonda.setText("Ronda: 0");
        actualizarGUI();
        botonJuego.setVisible(true);
        botonJuego.setImage(cargarImagen("start.png"));
        btnRESET.setVisible(false);
        estado = "START";
        for (int i = 0; i < 10; i++) {
            dadosGraficos[i].setImage(cargarImagen("d1.png"));
        }
    }
// actualiza visualmente la logica de la cola
    private void actualizarGUI() {
        root.getChildren().removeIf(node -> node instanceof Ficha); //borra las personas que esten en el turno anterior
        for (int i = 0; i < 10; i++) {
            Estacion est = miTablero.getEstacion(i);// observa lo que hay en la cola, para ver cada persona y ver donde ponerlo
            for (int j = 0; j < est.getCantidad(); j++) {
                Ficha f = est.obtenerFichaVisual(j);
                double x = posDados[i][0];
                double y = posDados[i][1];
                if (i == 3) { x += 100; y -= 100; }
                int col = j / 5;// 5 fichas por fila
                int row = j % 5;
                int espacio = 18;
                if (i >= 0 && i <= 2) {
                    f.setLayoutX(x + 70 + row * espacio);
                    f.setLayoutY(y + col * espacio); }
                else if (i >= 3 && i <= 5) {
                    f.setLayoutX(x + col * espacio);
                    f.setLayoutY(y + 60 + row * espacio); }
                else if (i >= 6 && i <= 8) {
                    f.setLayoutX(x - 25 - row * espacio);
                    f.setLayoutY(y + col * espacio); }
                else {
                    f.setLayoutX(x - 25 - row * espacio);
                    f.setLayoutY(y - col * espacio); }
                if (!root.getChildren().contains(f)) {//si la ficha no esta en el panel la añade
                    root.getChildren().add(f); }//la muestra
            }
        }
    }


    private Image cargarImagen(String nombre) {
        return new Image(getClass().getResource("/com/example/practica3/img/" + nombre).toExternalForm());
    }

    public static void main(String[] args) { launch(); }
}