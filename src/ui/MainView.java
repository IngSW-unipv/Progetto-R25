package ui;

import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;

import static java.awt.Color.green;
import static java.awt.SystemColor.menu;

public class MainView {

    BorderPane root = new BorderPane();

    public MainView() {

        // TOPBAR
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10));
        topBar.setStyle("-fx-background-color: white; -fx-border-color: black");
        topBar.setPrefHeight(40);

        // BOTTONE HAMBURGER
        Button menuBtn = new Button("☰");
        menuBtn.setStyle("-fx-font-size: 18px;");
        menuBtn.setFocusTraversable(false);

        // LOGO IN ALTO A SINISTRA
        ImageView logoSmall = new ImageView(
                new Image(getClass().getResourceAsStream("/logo_big.png"))
        );
        logoSmall.setFitHeight(60);
        logoSmall.setPreserveRatio(true);

        // SPAZIO VUOTO IN CENTRO
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // ETICHETTA PROFILO LOGGATO
        Label userLabel = new Label("Admin");
        userLabel.setStyle("-fx-text-fill: black; -fx-font-size: 20px;");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.getChildren().addAll(menuBtn,logoSmall, spacer, userLabel);
        
        // MENU LATERALE
        VBox menu = new VBox(20);
        menu.setPrefWidth(200);
        menu.setStyle("-fx-background-color: grey;");
        menu.setAlignment(Pos.TOP_CENTER);
        menu.setPadding(new Insets(50,0,0,0));

        Button clientiBtn = new Button("👤 Clienti");
        Button prenotazioniBtn = new Button("📅 Prenotazioni");
        Button camereBtn = new Button("🏨 Camere");
        Button soggiorniBtn = new Button("🛌 Soggiorni");
        Button ospitiBtn = new Button("👥 Ospiti");
        Button logoutBtn = new Button("🚪 Logout");

        menu.getChildren().addAll(clientiBtn,prenotazioniBtn,camereBtn,soggiorniBtn,ospitiBtn,logoutBtn);


        // PARTE CENTRALE
        VBox mainContent = new VBox(15);

        // DASHBOARD
        HBox dashboard = new HBox(10);
        dashboard.setPrefHeight(70);
        dashboard.setStyle("-fx-background-color: lightblue;");
        dashboard.setAlignment(Pos.CENTER);

        // TITOLO DASHBOARD
        Label pageTitle = new Label("Dashboard");
        pageTitle.setStyle("-fx-font-size: 40px;");
        dashboard.getChildren().addAll(pageTitle);

        // TOOLBAR
        HBox toolbar = new HBox(10);
        toolbar.setPrefHeight(20);
        toolbar.setPadding(new Insets(0,10,0,10));

        // BOTTONI TOOLBAR
        Button addBtn = new Button("+ Aggiungi");
        Button editBtn = new Button("✏ Modifica");
        Button deleteBtn = new Button("🗑 Elimina");

        editBtn.setDisable(true);
        deleteBtn.setDisable(true);

        // SPAZIO VUOTO
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // CASELLA DI RICERCA
        TextField searchField = new TextField();
        searchField.setPromptText("Cerca...");
        searchField.setPrefWidth(150);

        // BOTTONE RICERCA

        FontIcon icon = new FontIcon("mdi2m-magnify");
        Button btn = new Button("", icon);




        // FILTRO DI RICERCA
        ComboBox<String> filtroBox = new ComboBox<>();
        filtroBox.getItems().addAll("Tutti", "Attivi", "Inattivi");
        filtroBox.setValue("Tutti");

        toolbar.getChildren().addAll(addBtn,editBtn,deleteBtn,spacer,searchField,btn,filtroBox);

        // PARTE DINAMICA
        StackPane contentArea = new StackPane();
        contentArea.setPrefHeight(600);
        contentArea.setStyle("-fx-background-color: lightgrey;");

        mainContent.getChildren().addAll(dashboard, toolbar, contentArea);

        menuBtn.setOnAction(e -> {

            boolean isVisible = menu.isManaged();

            menu.setManaged(!isVisible);
            menu.setVisible(!isVisible);
        });


        root.setTop(topBar);
        root.setLeft(menu);
        root.setCenter(mainContent);


        // GESTIONE EVENTI

        clientiBtn.setOnAction(e -> {

            pageTitle.setText("Clienti");
            ClienteView view = new ClienteView(editBtn,deleteBtn);
            contentArea.getChildren().setAll(view.getView());
        });






    }

    public BorderPane getView() {
        return root;
    }
}
