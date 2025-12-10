package com.example.manchester;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ColaBlocking {
    private BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(100); // Capacidad para evitar bloqueos tempranos

    public void poner(int valor) throws InterruptedException {
        queue.put(valor);
    }

    public int tomar() throws InterruptedException {
        return queue.take();
    }

    public void finalizar(int numConsumidores) throws InterruptedException {
        queue.put(-1); // Valor especial para fin
    }
}