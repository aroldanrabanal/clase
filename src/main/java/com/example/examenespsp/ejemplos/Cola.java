package com.example.examenespsp.ejemplos;

public class Cola {
    private int numero;
    private boolean disponible = false;

    public synchronized void poner(int valor) throws InterruptedException {
        while (disponible) {          // Si ya hay dato → espera
            wait();
        }
        numero = valor;
        disponible = true;
        notifyAll();                 // Despierta a los consumidores
        System.out.println("Productor pone: " + valor);
    }

    // Consumidor llama a este método
    public synchronized int tomar() throws InterruptedException {
        while (!disponible) {         // Si no hay dato → espera
            wait();
        }
        disponible = false;
        notifyAll();                  // Despierta al productor
        System.out.println("Consumidor toma: " + numero);
        return numero;
    }
}
