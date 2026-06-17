package ui;

import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.kordamp.ikonli.javafx.FontIcon;

import static java.awt.Color.green;
import static java.awt.SystemColor.menu;

public class MainView {

    BorderPane root = new BorderPane();
    private Stage stage;

    public MainView(Stage stage) {

        root.setStyle("-fx-background-color: #F8FAFC;");
        this.stage = stage;

        // TOPBAR
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10));
        topBar.setStyle("-fx-background-color: linear-gradient(to right bottom,#1F5FAD, #4A3A8E,#75337F);");
        topBar.setAlignment(Pos.CENTER);
        topBar.setPrefHeight(40);

        // BOTTONE HAMBURGER
        Button menuBtn = new Button("☰");
        menuBtn.setStyle("-fx-background-color: transparent;" + "-fx-font-size: 18px;"+"-fx-text-fill: white");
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
        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px;");

        topBar.getChildren().addAll(menuBtn,logoSmall, spacer, userLabel);
        
        // MENU LATERALE
        VBox menu = new VBox(20);
        menu.setStyle(
                "-fx-background-color: #FFFFFF; " +
                        "-fx-border-color: #E2E8F0; " +
                        "-fx-border-width: 0 1 0 0; " + // Solo una linea sottile a destra per separarlo dal resto
                        "-fx-padding: 24 16 24 16;"
        );

        Button homeBtn = new Button("HOME");
        Button clientiBtn = new Button("CLIENTI");
        Button prenotazioniBtn = new Button("PRENOTAZIONI");
        Button camereBtn = new Button("CAMERE");
        Button soggiorniBtn = new Button("SOGGIORNI");
        Button ospitiBtn = new Button("OSPITI");
        Button logoutBtn = new Button("LOGOUT");

        Region spazioMenu = new Region();
        VBox.setVgrow(spazioMenu,Priority.ALWAYS);

        menu.getChildren().addAll(homeBtn,prenotazioniBtn,clientiBtn,camereBtn,soggiorniBtn,ospitiBtn,spazioMenu,logoutBtn);


        // PARTE CENTRALE
        VBox mainContent = new VBox(15);

        // DASHBOARD
        VBox dashboard = new VBox(10);
        dashboard.setPrefHeight(100);
        dashboard.setStyle("-fx-background-color: transparent;");
        dashboard.setAlignment(Pos.CENTER);

        // TITOLO DASHBOARD
        Label pageTitle = new Label("Home");

        Label pageSubtitle = new Label("");
        dashboard.getChildren().addAll(pageTitle,pageSubtitle);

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
        Button searchBtn = new Button("", icon);

        // FILTRO DI RICERCA
        ComboBox<String> filtroBox = new ComboBox<>();
        filtroBox.getItems().addAll("Tutti", "Attivi", "Inattivi");
        filtroBox.setValue("Tutti");

        toolbar.getChildren().addAll(addBtn,editBtn,deleteBtn,spacer,searchField,searchBtn,filtroBox);

        // PARTE DINAMICA
        StackPane contentArea = new StackPane();
        contentArea.setPrefHeight(600);

        mainContent.getChildren().addAll(dashboard, toolbar, contentArea);

        menuBtn.setOnAction(e -> {

            boolean isVisible = menu.isManaged();

            menu.setManaged(!isVisible);
            menu.setVisible(!isVisible);
        });


        root.setTop(topBar);
        root.setLeft(menu);
        root.setCenter(mainContent);

        // CSS
        homeBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        clientiBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        prenotazioniBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        camereBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16; " +
                        "-fx-cursor: hand"
        );

        soggiorniBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        ospitiBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        logoutBtn.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #475569; " + // Grigio scuro per il testo (riposante)
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px; " +
                        "-fx-background-radius: 6; " + // Angolo leggermente arrotondato, non a pillola
                        "-fx-alignment: CENTER_LEFT; " +
                        "-fx-padding: 12 16 12 16;" +
                        "-fx-cursor: hand"
        );

        pageTitle.setStyle("-fx-font-size: 30px; -fx-font-weight: 800; -fx-text-fill: #0F172A; -fx-padding: 20 0 0 5");
        pageSubtitle.setStyle("-fx-font-size: 24px; -fx-text-fill: darkgrey; -fx-font-weight: 300;");

        addBtn.setStyle(
                "-fx-background-color: #2563EB; " + // Blu professionale
                        "-fx-text-fill: white; " +
                        "-fx-font-weight: bold; " +
                        "-fx-background-radius: 6; " +
                        "-fx-padding: 8 16 8 16; " +
                        "-fx-cursor: hand;"
        );

        editBtn.setStyle("-fx-background-color: #F1F5F9; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand");
        deleteBtn.setStyle("-fx-background-color: #DC2626; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 8 16; -fx-cursor: hand");




        // GESTIONE EVENTI

        clientiBtn.setOnAction(e -> {

            pageTitle.setText("Clienti");
            pageSubtitle.setText("Gestione anagrafica e dati di contatto dei clienti");
            filtroBox.setDisable(true);
            searchBtn.setDisable(false);
            searchField.setDisable(false);
            addBtn.setDisable(true);
            deleteBtn.setDisable(true);
            ClienteView view = new ClienteView(editBtn,addBtn);
            contentArea.getChildren().setAll(view.getView());
        });

        logoutBtn.setOnAction(e -> {

            LoginView loginView = new LoginView(stage);
            stage.setScene(new Scene(loginView.getView(), 300, 300));
        });

        camereBtn.setOnAction(e -> {

            pageTitle.setText("Camere");
            pageSubtitle.setText("Stato e gestione camere");
            searchField.setDisable(true);
            searchBtn.setDisable(true);
            filtroBox.setDisable(false);
            addBtn.setDisable(false);
            deleteBtn.setDisable(true);
            CameraView cameraview = new CameraView(editBtn,addBtn);
            contentArea.getChildren().setAll(cameraview.getView());
        });

        ospitiBtn.setOnAction(e -> {

            pageTitle.setText("Ospiti");
            pageSubtitle.setText("Gestione anagrafica e dati degli ospiti");
            filtroBox.setDisable(false);
            searchBtn.setDisable(false);
            searchField.setDisable(false);
            deleteBtn.setDisable(true);
            addBtn.setDisable(true);
            OspiteView view = new OspiteView(editBtn,deleteBtn);
            contentArea.getChildren().setAll(view.getView());
        });

        prenotazioniBtn.setOnAction(e -> {
            pageTitle.setText("Prenotazioni");
            pageSubtitle.setText("Visualizzazione e gestione prenotazioni");
            filtroBox.setDisable(false);
            searchBtn.setDisable(false);
            searchField.setDisable(false);
            addBtn.setDisable(false);
            deleteBtn.setDisable(false);
            PrenotazioneView view = new PrenotazioneView(editBtn,deleteBtn);
            contentArea.getChildren().setAll(view.getView());

        });










    }

    public BorderPane getView() {
        return root;
    }
}
