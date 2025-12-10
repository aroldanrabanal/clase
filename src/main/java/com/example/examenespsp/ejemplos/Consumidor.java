package com.example.examenespsp.ejemplos;

public class Consumidor extends Thread {
    private Cola cola;
    private String nombre;

    public Consumidor(Cola c, String n) {
        this.cola = c;
        this.nombre = n;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            try {
                int valor = cola.tomar();
                Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
        System.out.println(nombre + " ha terminado");
    }
}