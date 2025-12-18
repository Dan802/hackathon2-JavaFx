package com.example.javafxapp.ui;

import com.example.javafxapp.Agenda;
import com.example.javafxapp.Contacto;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class AddContactView {
    private Agenda agenda;
    private Runnable onContactAdded;
    private VBox view;

    public AddContactView(Agenda agenda, Runnable onContactAdded) {
        this.agenda = agenda;
        this.onContactAdded = onContactAdded;
        createView();
    }

    private void createView() {
        view = new VBox(15);
        view.setAlignment(Pos.TOP_CENTER);
        view.setPadding(new Insets(30));
        view.setMaxWidth(600);

        Label titleLabel = new Label("Añadir Nuevo Contacto");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField nombreField = new TextField();
        nombreField.setPromptText("Nombre");
        nombreField.setPrefWidth(400);
        nombreField.setPrefHeight(35);

        TextField apellidoField = new TextField();
        apellidoField.setPromptText("Apellido");
        apellidoField.setPrefWidth(400);
        apellidoField.setPrefHeight(35);

        TextField telefonoField = new TextField();
        telefonoField.setPromptText("Teléfono (10 dígitos)");
        telefonoField.setPrefWidth(400);
        telefonoField.setPrefHeight(35);

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);
        messageLabel.setMaxWidth(400);
        messageLabel.setVisible(false);

        Button btnAdd = new Button("Añadir Contacto");
        btnAdd.setPrefWidth(400);
        btnAdd.setPrefHeight(40);
        btnAdd.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnAdd.setOnAction(e -> {
            messageLabel.setVisible(false);

            // Check if agenda is full
            if (agenda.agendaLlena()) {
                messageLabel.setText("La agenda está llena.");
                messageLabel.setTextFill(Color.RED);
                messageLabel.setVisible(true);
                return;
            }

            String nombre = nombreField.getText().trim();
            String apellido = apellidoField.getText().trim();
            String telefonoStr = telefonoField.getText().trim();

            // Validate inputs
            if (nombre.isEmpty() || apellido.isEmpty()) {
                messageLabel.setText("Por favor ingresa nombre y apellido.");
                messageLabel.setTextFill(Color.RED);
                messageLabel.setVisible(true);
                return;
            }

            // Validate phone
            long telefono = 0;
            try {
                telefono = Long.parseLong(telefonoStr);
                if (telefono < 0) {
                    messageLabel.setText("Error: el teléfono debe ser con números enteros positivos");
                    messageLabel.setTextFill(Color.RED);
                    messageLabel.setVisible(true);
                    return;
                }
                String strTelefono = Long.toString(telefono);
                if (strTelefono.length() != 10) {
                    messageLabel.setText("Error: El teléfono debe estar conformado por 10 dígitos");
                    messageLabel.setTextFill(Color.RED);
                    messageLabel.setVisible(true);
                    return;
                }
            } catch (NumberFormatException ex) {
                messageLabel.setText("Error: el teléfono debe contener solo números.");
                messageLabel.setTextFill(Color.RED);
                messageLabel.setVisible(true);
                return;
            }

            // Create and add contact
            Contacto nuevo = new Contacto(nombre, apellido, telefono);
            String result = agenda.anadirContacto(nuevo);

            if (result.contains("exitosamente")) {
                messageLabel.setText(result);
                messageLabel.setTextFill(Color.GREEN);
                messageLabel.setVisible(true);
                // Clear fields
                nombreField.clear();
                apellidoField.clear();
                telefonoField.clear();
                if (onContactAdded != null) {
                    onContactAdded.run();
                }
            } else {
                messageLabel.setText(result);
                messageLabel.setTextFill(Color.RED);
                messageLabel.setVisible(true);
            }
        });

        view.getChildren().addAll(
            titleLabel,
            nombreField,
            apellidoField,
            telefonoField,
            btnAdd,
            messageLabel
        );
    }

    public VBox getView() {
        return view;
    }
}

