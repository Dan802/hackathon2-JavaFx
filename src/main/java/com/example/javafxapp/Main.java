package com.example.javafxapp;

import java.util.ArrayList;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Initialize Agenda with default values
        ArrayList<Contacto> contactos = new ArrayList<>();
        Agenda agenda = new Agenda("Usuario", "Default", 0L, contactos);
        
        // Create and show the main controller
        AgendaController controller = new AgendaController(agenda);
        Scene scene = new Scene(controller.getRoot(), 900, 600);
        
        primaryStage.setTitle("Agenda de Contactos");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(500);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
