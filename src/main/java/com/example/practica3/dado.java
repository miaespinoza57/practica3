package com.example.practica3;

import java.util.Random;

public class dado {
    private Random random;

    public dado() {
        random = new Random();
    }

    public int lanzar() {
        return random.nextInt(6) + 1;
    }
}
