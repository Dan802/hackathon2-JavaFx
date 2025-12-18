package com.example.javafxapp.ui;

import com.example.javafxapp.Agenda;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class InitialSetupView {
    private Agenda agenda;
    private Runnable onInitialized;
    private VBox view;

    public InitialSetupView(Agenda agenda, Runnable onInitialized) {
        this.agenda = agenda;
        this.onInitialized = onInitialized;
        createView();
    }

    private void createView() {
        view = new VBox(20);
        view.setAlignment(Pos.CENTER);
        view.setPadding(new Insets(40));
        view.setMaxWidth(500);

        Label titleLabel = new Label("--- BIENVENIDO ---");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Label subtitleLabel = new Label("Creación de la agenda.\nIndica la opción deseada:");
        subtitleLabel.setStyle("-fx-font-size: 14px;");

        TextField sizeField = new TextField();
        sizeField.setPromptText("Tamaño de la agenda (mínimo 1)");
        sizeField.setMaxWidth(300);
        sizeField.setPrefHeight(35);

        Label errorLabel = new Label();
        errorLabel.setTextFill(Color.RED);
        errorLabel.setVisible(false);

        Button btnSetCustomSize = new Button("Definir el tamaño de la agenda");
        btnSetCustomSize.setPrefWidth(300);
        btnSetCustomSize.setPrefHeight(40);
        btnSetCustomSize.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnSetCustomSize.setOnAction(e -> {
            try {
                int size = Integer.parseInt(sizeField.getText().trim());
                if (size < 1) {
                    errorLabel.setText("El tamaño mínimo es de 1 contacto.");
                    errorLabel.setVisible(true);
                } else {
                    agenda.setMaximoLista(size);
                    errorLabel.setText("Has modificado el tamaño de la agenda a " + size + " contactos.");
                    errorLabel.setTextFill(Color.GREEN);
                    errorLabel.setVisible(true);
                }
            } catch (NumberFormatException ex) {
                errorLabel.setText("Por favor ingresa un número válido.");
                errorLabel.setTextFill(Color.RED);
                errorLabel.setVisible(true);
            }
        });

        Button btnUseDefault = new Button("Usar el tamaño por defecto (10)");
        btnUseDefault.setPrefWidth(300);
        btnUseDefault.setPrefHeight(40);
        btnUseDefault.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnUseDefault.setOnAction(e -> {
            agenda.setMaximoLista(10);
            errorLabel.setText("Tamaño por defecto (10 contactos) establecido.");
            errorLabel.setTextFill(Color.GREEN);
            errorLabel.setVisible(true);
        });

        Button btnContinue = new Button("Continuar");
        btnContinue.setPrefWidth(300);
        btnContinue.setPrefHeight(40);
        btnContinue.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-cursor: hand;");
        btnContinue.setOnAction(e -> {
            if (onInitialized != null) {
                onInitialized.run();
            }
        });

        view.getChildren().addAll(
            titleLabel,
            subtitleLabel,
            sizeField,
            btnSetCustomSize,
            btnUseDefault,
            errorLabel,
            btnContinue
        );
    }

    public VBox getView() {
        return view;
    }
}

