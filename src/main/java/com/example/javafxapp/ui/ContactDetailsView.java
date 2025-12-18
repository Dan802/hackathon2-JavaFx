package com.example.javafxapp.ui;

import com.example.javafxapp.Agenda;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class ContactDetailsView {
    private Agenda agenda;
    private Runnable onContactModified;
    private VBox view;

    public ContactDetailsView(Agenda agenda, Runnable onContactModified) {
        this.agenda = agenda;
        this.onContactModified = onContactModified;
        createView();
    }

    private void createView() {
        view = new VBox(15);
        view.setAlignment(Pos.TOP_CENTER);
        view.setPadding(new Insets(30));
        view.setMaxWidth(600);

        Label titleLabel = new Label("Modificar Teléfono / Eliminar Contacto");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Modify phone section
        VBox modifySection = new VBox(10);
        modifySection.setAlignment(Pos.TOP_LEFT);
        modifySection.setPadding(new Insets(15));
        modifySection.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label modifyLabel = new Label("Modificar Teléfono:");
        modifyLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        TextField modificarNombreField = new TextField();
        modificarNombreField.setPromptText("Nombre");
        modificarNombreField.setPrefWidth(400);
        modificarNombreField.setPrefHeight(35);

        TextField modificarApellidoField = new TextField();
        modificarApellidoField.setPromptText("Apellido");
        modificarApellidoField.setPrefWidth(400);
        modificarApellidoField.setPrefHeight(35);

        TextField modificarTelefonoField = new TextField();
        modificarTelefonoField.setPromptText("Nuevo Teléfono (10 dígitos)");
        modificarTelefonoField.setPrefWidth(400);
        modificarTelefonoField.setPrefHeight(35);

        Label modifyMessageLabel = new Label();
        modifyMessageLabel.setWrapText(true);
        modifyMessageLabel.setMaxWidth(400);
        modifyMessageLabel.setVisible(false);

        Button btnModify = new Button("Actualizar Teléfono");
        btnModify.setPrefWidth(400);
        btnModify.setPrefHeight(40);
        btnModify.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnModify.setOnAction(e -> {
            modifyMessageLabel.setVisible(false);

            String nombre = modificarNombreField.getText().trim().toLowerCase();
            String apellido = modificarApellidoField.getText().trim().toLowerCase();
            String telefonoStr = modificarTelefonoField.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty()) {
                modifyMessageLabel.setText("Por favor ingresa nombre y apellido.");
                modifyMessageLabel.setTextFill(Color.RED);
                modifyMessageLabel.setVisible(true);
                return;
            }

            // Validate phone
            long nuevoTelefono = 0;
            try {
                nuevoTelefono = Long.parseLong(telefonoStr);
                if (nuevoTelefono < 0) {
                    modifyMessageLabel.setText("Error: el teléfono debe ser con números enteros positivos");
                    modifyMessageLabel.setTextFill(Color.RED);
                    modifyMessageLabel.setVisible(true);
                    return;
                }
                String strTelefono = Long.toString(nuevoTelefono);
                if (strTelefono.length() != 10) {
                    modifyMessageLabel.setText("Error: El teléfono debe estar conformado por 10 dígitos");
                    modifyMessageLabel.setTextFill(Color.RED);
                    modifyMessageLabel.setVisible(true);
                    return;
                }
            } catch (NumberFormatException ex) {
                modifyMessageLabel.setText("Error: el teléfono debe contener solo números.");
                modifyMessageLabel.setTextFill(Color.RED);
                modifyMessageLabel.setVisible(true);
                return;
            }

            String result = agenda.modificarTelefono(nombre, apellido, nuevoTelefono);
            if (result.contains("exitosamente")) {
                modifyMessageLabel.setText(result);
                modifyMessageLabel.setTextFill(Color.GREEN);
                modificarNombreField.clear();
                modificarApellidoField.clear();
                modificarTelefonoField.clear();
                if (onContactModified != null) {
                    onContactModified.run();
                }
            } else {
                modifyMessageLabel.setText(result);
                modifyMessageLabel.setTextFill(Color.RED);
            }
            modifyMessageLabel.setVisible(true);
        });

        modifySection.getChildren().addAll(
            modifyLabel,
            modificarNombreField,
            modificarApellidoField,
            modificarTelefonoField,
            btnModify,
            modifyMessageLabel
        );

        // Delete section
        VBox deleteSection = new VBox(10);
        deleteSection.setAlignment(Pos.TOP_LEFT);
        deleteSection.setPadding(new Insets(15));
        deleteSection.setStyle("-fx-background-color: #fff3e0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label deleteLabel = new Label("Eliminar Contacto:");
        deleteLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        TextField eliminarNombreField = new TextField();
        eliminarNombreField.setPromptText("Nombre");
        eliminarNombreField.setPrefWidth(400);
        eliminarNombreField.setPrefHeight(35);

        TextField eliminarApellidoField = new TextField();
        eliminarApellidoField.setPromptText("Apellido");
        eliminarApellidoField.setPrefWidth(400);
        eliminarApellidoField.setPrefHeight(35);

        Label deleteMessageLabel = new Label();
        deleteMessageLabel.setWrapText(true);
        deleteMessageLabel.setMaxWidth(400);
        deleteMessageLabel.setVisible(false);

        Button btnDelete = new Button("Eliminar Contacto");
        btnDelete.setPrefWidth(400);
        btnDelete.setPrefHeight(40);
        btnDelete.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnDelete.setOnAction(e -> {
            deleteMessageLabel.setVisible(false);

            String nombre = eliminarNombreField.getText().trim().toLowerCase();
            String apellido = eliminarApellidoField.getText().trim().toLowerCase();

            if (nombre.isEmpty() || apellido.isEmpty()) {
                deleteMessageLabel.setText("Por favor ingresa nombre y apellido.");
                deleteMessageLabel.setTextFill(Color.RED);
                deleteMessageLabel.setVisible(true);
                return;
            }

            // Confirmation dialog
            Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
            confirmDialog.setTitle("Confirmar Eliminación");
            confirmDialog.setHeaderText("¿Estás seguro de que deseas eliminar este contacto?");
            confirmDialog.setContentText("Nombre: " + nombre + "\nApellido: " + apellido);

            confirmDialog.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    String result = agenda.eliminarContacto(nombre, apellido);
                    if (result.contains("eliminado")) {
                        deleteMessageLabel.setText(result);
                        deleteMessageLabel.setTextFill(Color.GREEN);
                        eliminarNombreField.clear();
                        eliminarApellidoField.clear();
                        if (onContactModified != null) {
                            onContactModified.run();
                        }
                    } else {
                        deleteMessageLabel.setText(result);
                        deleteMessageLabel.setTextFill(Color.RED);
                    }
                    deleteMessageLabel.setVisible(true);
                }
            });
        });

        deleteSection.getChildren().addAll(
            deleteLabel,
            eliminarNombreField,
            eliminarApellidoField,
            btnDelete,
            deleteMessageLabel
        );

        view.getChildren().addAll(titleLabel, modifySection, deleteSection);
    }

    public VBox getView() {
        return view;
    }
}

