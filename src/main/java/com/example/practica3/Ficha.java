package com.example.practica3;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
/*
* Esta clase son las personas en la cola
* */
public class Ficha extends Circle {
    public Ficha(Color color) {
        super(8); // radio
        this.setFill(color);
        this.setStroke(Color.BLACK);
    }
}