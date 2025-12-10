package com.example.examenespsp.examen1;

import javafx.application.Platform;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Parcela {
    private Rectangle vista;
    private EstadoCultivo estado = EstadoCultivo.SIN_PLANTAR;
    private Thread hiloCrecimiento;
    private boolean necesitaRiego = false;
    private boolean regada = false;
    private double progreso = 0;
    private final Object lock = new Object();

    public Parcela(double x, double y) {
        vista = new Rectangle(x, y, 100, 100);
        vista.setFill(Color.BROWN); // Sin plantar
        vista.setStroke(Color.BLACK);

        vista.setOnMouseClicked(e -> sembrar());
    }

    public Rectangle getVista() {
        return vista;
    }

    public void sembrar() {
        if (estado == EstadoCultivo.SIN_PLANTAR) {
            estado = EstadoCultivo.CRECIENDO;
            Platform.runLater(() -> vista.setFill(Color.GREEN));
            necesitaRiego = true;
            iniciarHiloCrecimiento();
        }
    }

    private void iniciarHiloCrecimiento() {
        hiloCrecimiento = new Thread(() -> {
            while (progreso < 100) {
                synchronized (lock) {
                    while (necesitaRiego && !regada) {
                        try {
                            lock.wait(); // Espera riego
                        } catch (InterruptedException e) {}
                    }
                    regada = false;
                    progreso += 10; // Avanza crecimiento
                    if (progreso >= 100) {
                        estado = EstadoCultivo.LISTO_PARA_COSECHA;
                        Platform.runLater(() -> vista.setFill(Color.GOLD));
                    }
                    necesitaRiego = true;
                    lock.notifyAll(); // Notifica riego necesario
                }
                try {
                    Thread.sleep(1000); // Tiempo por fase
                } catch (InterruptedException e) {}
            }
        });
        hiloCrecimiento.start();
    }

    public void cosechar() {
        if (estado == EstadoCultivo.LISTO_PARA_COSECHA) {
            estado = EstadoCultivo.SIN_PLANTAR;
            progreso = 0;
            Platform.runLater(() -> vista.setFill(Color.BROWN));
            if (hiloCrecimiento != null) hiloCrecimiento.interrupt();
        }
    }

    public void regar() {
        synchronized (lock) {
            regada = true;
            necesitaRiego = false;
            lock.notifyAll(); // Despierta hilo de crecimiento
        }
    }

    public boolean necesitaRiego() {
        return necesitaRiego;
    }

    public void pausar() {
        if (hiloCrecimiento != null) hiloCrecimiento.interrupt(); // Pausa temporal
    }

    public void reanudar() {
        if (estado == EstadoCultivo.CRECIENDO) iniciarHiloCrecimiento(); // Reinicia hilo
    }
}