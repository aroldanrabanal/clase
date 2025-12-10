package com.example.examenespsp.ejemplos;

public class Productor extends Thread {
    private Cola cola;

    public Productor(Cola c) { this.cola = c; }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                cola.poner(i);
                Thread.sleep(300);
            } catch (InterruptedException e) {}
        }
    }
}