package com.example.javafxapp.ui;

import com.example.javafxapp.Agenda;
import com.example.javafxapp.Contacto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class ContactListView {
    private Agenda agenda;
    private VBox view;
    private TableView<Contacto> tableView;
    private ObservableList<Contacto> contactList;

    public ContactListView(Agenda agenda) {
        this.agenda = agenda;
        this.contactList = FXCollections.observableArrayList();
        createView();
    }

    private void createView() {
        view = new VBox(15);
        view.setAlignment(Pos.TOP_CENTER);
        view.setPadding(new Insets(20));

        Label titleLabel = new Label("Lista de Contactos");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // Create TableView
        tableView = new TableView<>();
        tableView.setPrefHeight(400);
        tableView.setPrefWidth(700);

        // Create columns
        TableColumn<Contacto, String> nombreColumn = new TableColumn<>("Nombre");
        nombreColumn.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        nombreColumn.setPrefWidth(200);

        TableColumn<Contacto, String> apellidoColumn = new TableColumn<>("Apellido");
        apellidoColumn.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        apellidoColumn.setPrefWidth(200);

        TableColumn<Contacto, Long> telefonoColumn = new TableColumn<>("Teléfono");
        telefonoColumn.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        telefonoColumn.setPrefWidth(300);

        tableView.getColumns().addAll(nombreColumn, apellidoColumn, telefonoColumn);
        tableView.setItems(contactList);

        // Empty state label
        Label emptyLabel = new Label("Actualmente no hay contactos en la agenda.");
        emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #666;");
        tableView.setPlaceholder(emptyLabel);

        Button btnRefresh = new Button("Actualizar Lista");
        btnRefresh.setPrefWidth(200);
        btnRefresh.setPrefHeight(35);
        btnRefresh.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand;");
        btnRefresh.setOnAction(e -> refresh());

        view.getChildren().addAll(titleLabel, tableView, btnRefresh);
    }

    public void refresh() {
        contactList.clear();
        contactList.addAll(agenda.listarContactos());
    }

    public VBox getView() {
        return view;
    }
}

