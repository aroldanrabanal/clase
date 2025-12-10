package com.example.examenespsp.examen1;

import javafx.application.Platform;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;

public class Riego extends Thread {
    private Parcela[] parcelas;
    private Circle aspersor;
    private boolean activo = true;

    public Riego(Parcela[] parcelas) {
        this.parcelas = parcelas;
        aspersor = new Circle(10, Color.BLUE);
        aspersor.setVisible(false);
    }

    public Circle getAspersor() {
        return aspersor;
    }

    @Override
    public void run() {
        while (activo) {
            for (Parcela p : parcelas) {
                if (p.necesitaRiego()) {
                    Platform.runLater(() -> {
                        aspersor.setCenterX(p.getVista().getX() + 50);
                        aspersor.setCenterY(p.getVista().getY() + 50);
                        aspersor.setVisible(true);
                    });
                    try {
                        Thread.sleep(500); // Tiempo de riego
                    } catch (InterruptedException e) {}
                    p.regar();
                    Platform.runLater(() -> aspersor.setVisible(false));
                }
            }
            try {
                Thread.sleep(1000); // Intervalo de chequeo
            } catch (InterruptedException e) {}
        }
    }

    public void detener() {
        activo = false;
        interrupt();
    }
}