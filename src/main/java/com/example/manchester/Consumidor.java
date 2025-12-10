package com.example.manchester;

import javafx.application.Platform;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Consumidor extends Thread {
    private ColaBlocking cola;
    private GraphicsContext gc;
    private static double x = 0; // Compartida
    private static final Object lock = new Object(); // Lock para x
    private double y = 100; // Bajo inicial
    private double alto = 50; // Altura onda

    public Consumidor(ColaBlocking c, GraphicsContext g) {
        cola = c;
        gc = g;
    }

    public void run() {
        double prevY = y;
        try {
            while (true) {
                int transicion = cola.tomar();
                if (transicion == -1) break;

                double newY = transicion == 1 ? alto : 100;
                double finalPrevY = prevY;
                double finalNewY = newY;

                Platform.runLater(() -> {
                    gc.setStroke(Color.BLACK);
                    gc.setLineWidth(2);
                    gc.beginPath();
                    gc.strokeLine(x, finalPrevY, x + 20, finalPrevY); // Horizontal primera mitad
                    gc.strokeLine(x + 20, finalPrevY, x + 20, finalNewY); // Vertical segunda mitad
                    gc.closePath();
                });

                synchronized (lock) {
                    x += 20;
                }
                prevY = newY;
                Thread.sleep(300); // Delay para ver progreso
            }
        } catch (InterruptedException e) {}
        System.out.println("Consumidor terminado");
    }
}