package com.example.manchester;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {
    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(800, 200);
        VBox root = new VBox(canvas);
        Button iniciar = new Button("Iniciar");
        root.getChildren().add(iniciar);

        Scene scene = new Scene(root, 800, 300);
        stage.setScene(scene);
        stage.setTitle("Código Manchester - SAFA");
        stage.show();

        ColaBlocking cola = new ColaBlocking();

        iniciar.setOnAction(e -> {
            Productor p = new Productor(cola, "input.txt");
            Consumidor c1 = new Consumidor(cola, canvas.getGraphicsContext2D());
            Consumidor c2 = new Consumidor(cola, canvas.getGraphicsContext2D());

            p.start();
            c1.start();
            c2.start();
        });
    }
}