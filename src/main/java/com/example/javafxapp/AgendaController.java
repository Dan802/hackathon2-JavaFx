package com.example.javafxapp;

import com.example.javafxapp.ui.*;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class AgendaController {
    private Agenda agenda;
    private BorderPane root;
    private VBox navigationPane;
    private StackPane contentArea;
    private HBox statusBar;
    
    private InitialSetupView initialSetupView;
    private AddContactView addContactView;
    private ContactListView contactListView;
    private SearchContactView searchContactView;
    private ContactDetailsView contactDetailsView;
    
    private boolean agendaInitialized = false;

    public AgendaController(Agenda agenda) {
        this.agenda = agenda;
        initializeUI();
    }

    private void initializeUI() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f5f5;");

        // Create status bar
        createStatusBar();
        
        // Create navigation
        createNavigation();
        
        // Create content area
        contentArea = new StackPane();
        contentArea.setPadding(new Insets(20));
        
        // Create views
        initialSetupView = new InitialSetupView(agenda, this::onAgendaInitialized);
        addContactView = new AddContactView(agenda, this::refreshStatus);
        contactListView = new ContactListView(agenda);
        searchContactView = new SearchContactView(agenda);
        contactDetailsView = new ContactDetailsView(agenda, this::refreshStatus);
        
        // Show initial setup if not initialized
        if (!agendaInitialized) {
            showInitialSetup();
        } else {
            showAddContact();
        }
        
        root.setTop(statusBar);
        root.setLeft(navigationPane);
        root.setCenter(contentArea);
    }

    private void createStatusBar() {
        statusBar = new HBox(15);
        statusBar.setPadding(new Insets(10));
        statusBar.setStyle("-fx-background-color: #e0e0e0; -fx-border-color: #b0b0b0; -fx-border-width: 0 0 1 0;");
        
        Label statusLabel = new Label("Estado: ");
        statusLabel.setStyle("-fx-font-weight: bold;");
        
        Label agendaSizeLabel = new Label();
        agendaSizeLabel.setId("agendaSizeLabel");
        
        Label availableSpacesLabel = new Label();
        availableSpacesLabel.setId("availableSpacesLabel");
        
        Label totalContactsLabel = new Label();
        totalContactsLabel.setId("totalContactsLabel");
        
        statusBar.getChildren().addAll(statusLabel, agendaSizeLabel, availableSpacesLabel, totalContactsLabel);
        refreshStatus();
    }

    private void createNavigation() {
        navigationPane = new VBox(10);
        navigationPane.setPadding(new Insets(20, 10, 20, 10));
        navigationPane.setStyle("-fx-background-color: #ffffff; -fx-border-color: #b0b0b0; -fx-border-width: 0 1 0 0;");
        navigationPane.setMinWidth(150);
        navigationPane.setMaxWidth(150);

        Button btnAddContact = createNavButton("Añadir Contacto", this::showAddContact);
        Button btnListContacts = createNavButton("Listar Contactos", this::showContactList);
        Button btnSearchContact = createNavButton("Buscar Contacto", this::showSearchContact);
        Button btnModifyDelete = createNavButton("Modificar/Eliminar", this::showContactDetails);

        navigationPane.getChildren().addAll(btnAddContact, btnListContacts, btnSearchContact, btnModifyDelete);
    }

    private Button createNavButton(String text, Runnable action) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setPrefHeight(40);
        button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 12px; -fx-cursor: hand;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #45a049; -fx-text-fill: white; -fx-font-size: 12px; -fx-cursor: hand;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 12px; -fx-cursor: hand;"));
        button.setOnAction(e -> action.run());
        return button;
    }

    private void showInitialSetup() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(initialSetupView.getView());
        navigationPane.setVisible(false);
    }

    private void onAgendaInitialized() {
        agendaInitialized = true;
        navigationPane.setVisible(true);
        refreshStatus();
        showAddContact();
    }

    private void showAddContact() {
        if (!agendaInitialized) {
            showInitialSetup();
            return;
        }
        contentArea.getChildren().clear();
        contentArea.getChildren().add(addContactView.getView());
    }

    private void showContactList() {
        if (!agendaInitialized) {
            showInitialSetup();
            return;
        }
        contentArea.getChildren().clear();
        contactListView.refresh();
        contentArea.getChildren().add(contactListView.getView());
    }

    private void showSearchContact() {
        if (!agendaInitialized) {
            showInitialSetup();
            return;
        }
        contentArea.getChildren().clear();
        contentArea.getChildren().add(searchContactView.getView());
    }

    private void showContactDetails() {
        if (!agendaInitialized) {
            showInitialSetup();
            return;
        }
        contentArea.getChildren().clear();
        contentArea.getChildren().add(contactDetailsView.getView());
    }

    public void refreshStatus() {
        if (statusBar == null) return;
        
        Label agendaSizeLabel = (Label) statusBar.lookup("#agendaSizeLabel");
        Label availableSpacesLabel = (Label) statusBar.lookup("#availableSpacesLabel");
        Label totalContactsLabel = (Label) statusBar.lookup("#totalContactsLabel");
        
        if (agendaSizeLabel != null) {
            agendaSizeLabel.setText("Tamaño: " + agenda.getMaximoLista());
        }
        if (availableSpacesLabel != null) {
            int available = agenda.espacioDisponible();
            availableSpacesLabel.setText("Disponibles: " + available);
            if (available == 0) {
                availableSpacesLabel.setTextFill(Color.RED);
            } else {
                availableSpacesLabel.setTextFill(Color.BLACK);
            }
        }
        if (totalContactsLabel != null) {
            totalContactsLabel.setText("Total: " + agenda.getContactos().size());
        }
    }

    public BorderPane getRoot() {
        return root;
    }
}

