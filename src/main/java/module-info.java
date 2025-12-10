module com.example.examenespsp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;

    opens com.example.examenespsp to javafx.fxml;
    exports com.example.examenespsp;
    opens com.example.examenespsp.examen1 to javafx.fxml, javafx.graphics;
    exports com.example.examenespsp.examen1;
    opens com.example.manchester to javafx.graphics;
    exports com.example.manchester;
}