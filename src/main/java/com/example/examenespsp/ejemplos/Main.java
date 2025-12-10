package com.example.examenespsp.ejemplos;

public class Main {
    public static void main(String[] args) {
        Cola cola = new Cola();

        Productor p = new Productor(cola);
        Consumidor c1 = new Consumidor(cola, "Pepe");
        Consumidor c2 = new Consumidor(cola, "María");

        p.start();
        c1.start();
        c2.start();
    }
}