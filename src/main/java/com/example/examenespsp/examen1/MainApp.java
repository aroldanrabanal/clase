package com.example.examenespsp.examen1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class MainApp extends Application {
    private Parcela[] parcelas = new Parcela[4];
    private Riego sistemaRiego;
    private boolean simulacionPausada = false;
    private double velocidadCrecimiento = 1.0;

    private Pane root;
    @Override
    public void start(Stage stage) {
        root = new Pane();
        root.setStyle("-fx-background-color: #d2b48c;"); // Fondo granja

        // Parcelas en cuadrícula
        parcelas[0] = new Parcela(100, 100);
        parcelas[1] = new Parcela(250, 100);
        parcelas[2] = new Parcela(100, 250);
        parcelas[3] = new Parcela(250, 250);

        for (Parcela p : parcelas) {
            root.getChildren().add(p.getVista());
        }

        // Botones
        Button iniciar = new Button("Iniciar");
        iniciar.setLayoutX(400); iniciar.setLayoutY(100);
        iniciar.setOnAction(e -> iniciarSimulacion());

        Button pausar = new Button("Pausar/Reanudar");
        pausar.setLayoutX(400); pausar.setLayoutY(150);
        pausar.setOnAction(e -> pausarReanudar());

        Button reiniciar = new Button("Reiniciar");
        reiniciar.setLayoutX(400); reiniciar.setLayoutY(200);
        reiniciar.setOnAction(e -> reiniciar());

        // Slider para velocidad
        Slider sliderVelocidad = new Slider(0.5, 2.0, 1.0);
        sliderVelocidad.setLayoutX(400); sliderVelocidad.setLayoutY(250);
        sliderVelocidad.valueProperty().addListener((obs, old, newVal) -> velocidadCrecimiento = newVal.doubleValue());

        root.getChildren().addAll(iniciar, pausar, reiniciar, sliderVelocidad);

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Simulador Granja Automatizada - UD2 SAFA");
        stage.setScene(scene);
        stage.show();
    }

    private void iniciarSimulacion() {
        if (sistemaRiego == null) {
            sistemaRiego = new Riego(parcelas);
            sistemaRiego.start();
            root.getChildren().add(sistemaRiego.getAspersor());
        }
    }

    private void pausarReanudar() {
        simulacionPausada = !simulacionPausada;
        for (Parcela p : parcelas) {
            if (simulacionPausada) p.pausar();
            else p.reanudar();
        }
    }

    private void reiniciar() {
        if (sistemaRiego != null) sistemaRiego.detener();
        for (Parcela p : parcelas) p.cosechar();
        sistemaRiego = null;
    }

    public static void main(String[] args) {
        launch();
    }
}