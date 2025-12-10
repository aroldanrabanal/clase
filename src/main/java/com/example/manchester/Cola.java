package com.example.manchester;

public class Cola {
    private int transicion;
    private boolean disponible = false;
    private boolean fin = false;

    public synchronized void poner(int valor) throws InterruptedException {
        while (disponible && !fin) wait();
        transicion = valor;
        disponible = true;
        notifyAll();
    }

    public synchronized int tomar() throws InterruptedException {
        while (!disponible && !fin) wait();
        if (fin) return -1; // Indicador de fin
        disponible = false;
        notifyAll();
        return transicion;
    }

    public synchronized void finalizar() {
        fin = true;
        notifyAll(); // Despierta a todos para que terminen
    }
}