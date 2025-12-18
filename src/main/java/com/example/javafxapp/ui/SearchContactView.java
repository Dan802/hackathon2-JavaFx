package com.example.javafxapp.ui;

import com.example.javafxapp.Agenda;
import com.example.javafxapp.Contacto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class SearchContactView {
    private Agenda agenda;
    private VBox view;
    private TableView<Contacto> resultsTable;
    private ObservableList<Contacto> searchResults;
    private Label verifyResultLabel;

    public SearchContactView(Agenda agenda) {
        this.agenda = agenda;
        this.searchResults = FXCollections.observableArrayList();
        createView();
    }

    private void createView() {
        view = new VBox(20);
        view.setAlignment(Pos.TOP_CENTER);
        view.setPadding(new Insets(20));

        Label titleLabel = new Label("Buscar y Verificar Contactos");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Search section
        VBox searchSection = new VBox(10);
        searchSection.setAlignment(Pos.TOP_LEFT);
        searchSection.setPadding(new Insets(10));
        searchSection.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label searchLabel = new Label("Buscar Contacto por Nombre:");
        searchLabel.setStyle("-fx-font-weight: bold;");

        HBox searchBox = new HBox(10);
        TextField searchField = new TextField();
        searchField.setPromptText("Ingrese el nombre a buscar");
        searchField.setPrefWidth(300);
        searchField.setPrefHeight(35);

        Button btnSearch = new Button("Buscar");
        btnSearch.setPrefWidth(100);
        btnSearch.setPrefHeight(35);
        btnSearch.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnSearch.setOnAction(e -> {
            String buscarNombre = searchField.getText().trim();
            if (buscarNombre.isEmpty()) {
                return;
            }

            searchResults.clear();
            java.util.ArrayList<Contacto> encontrados = agenda.buscaContacto(buscarNombre);
            searchResults.addAll(encontrados);
        });

        searchBox.getChildren().addAll(searchField, btnSearch);

        // Results table
        resultsTable = new TableView<>();
        resultsTable.setPrefHeight(250);
        resultsTable.setPrefWidth(600);

        TableColumn<Contacto, String> nombreColumn = new TableColumn<>("Nombre");
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        nombreColumn.setPrefWidth(150);

        TableColumn<Contacto, String> apellidoColumn = new TableColumn<>("Apellido");
        apellidoColumn.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        apellidoColumn.setPrefWidth(150);

        TableColumn<Contacto, Long> telefonoColumn = new TableColumn<>("Teléfono");
        telefonoColumn.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        telefonoColumn.setPrefWidth(300);

        resultsTable.getColumns().addAll(nombreColumn, apellidoColumn, telefonoColumn);
        resultsTable.setItems(searchResults);

        Label emptyLabel = new Label("No se encontraron contactos.");
        emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #666;");
        resultsTable.setPlaceholder(emptyLabel);

        searchSection.getChildren().addAll(searchLabel, searchBox, resultsTable);

        // Verify section
        VBox verifySection = new VBox(10);
        verifySection.setAlignment(Pos.TOP_LEFT);
        verifySection.setPadding(new Insets(10));
        verifySection.setStyle("-fx-background-color: #f0f0f0; -fx-border-radius: 5; -fx-background-radius: 5;");

        Label verifyLabel = new Label("Verificar si un Contacto Existe:");
        verifyLabel.setStyle("-fx-font-weight: bold;");

        HBox verifyFields = new HBox(10);
        TextField verifyNombreField = new TextField();
        verifyNombreField.setPromptText("Nombre");
        verifyNombreField.setPrefWidth(200);
        verifyNombreField.setPrefHeight(35);

        TextField verifyApellidoField = new TextField();
        verifyApellidoField.setPromptText("Apellido");
        verifyApellidoField.setPrefWidth(200);
        verifyApellidoField.setPrefHeight(35);

        Button btnVerify = new Button("Verificar");
        btnVerify.setPrefWidth(100);
        btnVerify.setPrefHeight(35);
        btnVerify.setStyle("-fx-background-color: #FF9800; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnVerify.setOnAction(e -> {
            String nombre = verifyNombreField.getText().trim();
            String apellido = verifyApellidoField.getText().trim();

            if (nombre.isEmpty() || apellido.isEmpty()) {
                verifyResultLabel.setText("Por favor ingresa nombre y apellido.");
                verifyResultLabel.setTextFill(Color.RED);
                verifyResultLabel.setVisible(true);
                return;
            }

            Contacto tempContacto = new Contacto(nombre, apellido, 0);
            boolean existe = agenda.existeContacto(tempContacto);

            if (existe) {
                verifyResultLabel.setText("El contacto ya existe");
                verifyResultLabel.setTextFill(Color.GREEN);
            } else {
                verifyResultLabel.setText("El contacto no existe");
                verifyResultLabel.setTextFill(Color.RED);
            }
            verifyResultLabel.setVisible(true);
        });

        verifyFields.getChildren().addAll(verifyNombreField, verifyApellidoField, btnVerify);

        verifyResultLabel = new Label();
        verifyResultLabel.setWrapText(true);
        verifyResultLabel.setMaxWidth(500);
        verifyResultLabel.setVisible(false);

        verifySection.getChildren().addAll(verifyLabel, verifyFields, verifyResultLabel);

        view.getChildren().addAll(titleLabel, searchSection, verifySection);
    }

    public VBox getView() {
        return view;
    }
}

