package com.example.practica3;

import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Graficas {

    public static void mostrarGraficaPorEstacion(Tablero miTablero) {
        Stage stage = new Stage();
        stage.setTitle("Actividad por Estación");

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        xAxis.setLabel("Ronda");
        yAxis.setLabel("Personas");

        BarChart<String, Number> chart = new BarChart<>(xAxis, yAxis);
        chart.setTitle("Estación 1");
        chart.setPrefSize(800, 450);

        actualizarSeriesChart(chart, miTablero, 0);

        FlowPane botonesPane = new FlowPane(10, 10);
        botonesPane.setStyle("-fx-padding: 10; -fx-alignment: center;");
// ciclo de los botones de las estaciones
        for (int i = 0; i < 10; i++) {
            Button btn = new Button("E" + (i + 1));
            btn.setPrefWidth(70);
            final int index = i;

            btn.setOnAction(e -> {
                chart.setTitle("Estación " + (index + 1));
                actualizarSeriesChart(chart, miTablero, index);
            });

            botonesPane.getChildren().add(btn);
        }

        BorderPane root = new BorderPane();
        root.setCenter(chart);
        root.setBottom(botonesPane);
        root.setStyle("-fx-background-color: #f4f4f4;");

        stage.setScene(new Scene(root, 950, 600));
        stage.show();
    }

    private static void actualizarSeriesChart(BarChart<String, Number> chart, Tablero miTablero, int estacionIndex) {
        chart.getData().clear();

        ArrayList<Integer> movidos = miTablero.getHistorialMovidoEstacion(estacionIndex);
        ArrayList<Integer> capacidades = miTablero.getHistorialCapacidadEstacion(estacionIndex);

        XYChart.Series<String, Number> serieMovidos = new XYChart.Series<>();
        serieMovidos.setName("Movidos");

        XYChart.Series<String, Number> serieCapacidad = new XYChart.Series<>();
        serieCapacidad.setName("Capacidad");

        for (int j = 0; j < movidos.size(); j++) {
            String ronda = "R" + (j + 1);
            serieMovidos.getData().add(new XYChart.Data<>(ronda, movidos.get(j)));
            serieCapacidad.getData().add(new XYChart.Data<>(ronda, capacidades.get(j)));
        }

        chart.getData().addAll(serieMovidos, serieCapacidad);
    }

    public static void mostrarGraficaBarras(ArrayList<Integer> datos, String titulo) {
        Stage stage = new Stage();

        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        x.setLabel("Ronda");
        y.setLabel("Valor");

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setTitle(titulo);

        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        serie.setName(titulo);

        int acumulado = 0;

        for (int i = 0; i < datos.size(); i++) {
            int valor = datos.get(i);

            if (titulo.equals("Throughput")) {
                acumulado += valor;
                serie.getData().add(new XYChart.Data<>("R" + (i + 1), acumulado));
            } else {
                serie.getData().add(new XYChart.Data<>("R" + (i + 1), valor));
            }
        }

        chart.getData().add(serie);
        stage.setScene(new Scene(chart, 600, 400));
        stage.show();
    }
}