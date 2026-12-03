package com.sgiv;

import com.sgiv.vista.VentanaProductos;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Aplicacion extends Application {

    @Override
    public void start(Stage escenario) {
        Scene escena = new Scene(new VentanaProductos(), 1000, 600);
        escena.getStylesheets().add(getClass().getResource("/estilos.css").toExternalForm());
        escenario.setTitle("SGIV - Gestión de productos");
        escenario.setScene(escena);
        escenario.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
