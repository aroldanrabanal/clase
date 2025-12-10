package com.example.manchester;

import java.io.BufferedReader;
import java.io.FileReader;

public class Productor extends Thread {
    private ColaBlocking cola;
    private String fichero;
    private int numConsumidores = 2; // Ajusta si cambias

    public Productor(ColaBlocking c, String f) {
        cola = c;
        fichero = f;
    }

    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(fichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                for (char bit : linea.toCharArray()) {
                    if (bit == '0') {
                        cola.poner(1); // Primera mitad: alto (horizontal)
                        cola.poner(0); // Segunda mitad: bajo (vertical)
                    } else if (bit == '1') {
                        cola.poner(0); // Primera mitad: bajo (horizontal)
                        cola.poner(1); // Segunda mitad: alto (vertical)
                    }
                }
            }
            cola.finalizar(numConsumidores);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("Productor terminado");
    }
}