package ui;

import controller.CameraController;
import controller.OspiteController;
import controller.SoggiornoController;
import dao.CameraDAO;
import dao.OspiteDAO;
import dao.SoggiornoDAO;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.awt.*;
import java.util.Objects;

public class MainView {

    BorderPane root = new BorderPane();
    private Stage stage;

    private Button menuBtn, homeBtn, ospitiBtn, camereBtn, soggiorniBtn, logoutBtn, addBtn, editBtn;
    private Label pageTitle, pageSubtitle;
    private StackPane contentArea;
    private VBox menu;

    public MainView(Stage stage) {

        root.setStyle("-fx-background-color: #F8FAFC;");
        this.stage = stage;

        // TOPBAR
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(10));
        topBar.setStyle("-fx-background-color: linear-gradient(to right bottom,#1F5FAD, #4A3A8E,#75337F);");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPrefHeight(40);

        // BOTTONE HAMBURGER
        menuBtn = new Button("☰");
        menuBtn.setStyle("-fx-background-color: transparent;" + "-fx-font-size: 18px;"+"-fx-text-fill: white");
        menuBtn.setFocusTraversable(false);

        // LOGO IN ALTO A SINISTRA
        ImageView logoSmall = new ImageView(
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/logo_big.png")))
        );
        logoSmall.setFitHeight(60);
        logoSmall.setPreserveRatio(true);

        // SPAZIO VUOTO IN CENTRO
        Region topBarSpacer = new Region();
        HBox.setHgrow(topBarSpacer, Priority.ALWAYS);


        // ETICHETTA PROFILO LOGGATO
        Label userLabel = new Label("Receptionist");
        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px;");

        topBar.getChildren().addAll(menuBtn, logoSmall, topBarSpacer, userLabel);
        
        // MENU LATERALE
        menu = new VBox(20);
        menu.setStyle(
                "-fx-background-color: #FFFFFF; " +
                        "-fx-border-color: #E2E8F0; " +
                        "-fx-border-width: 0 1 0 0; " + // Solo una linea sottile a destra per separarlo dal resto
                        "-fx-padding: 24 16 24 16;"
        );

        homeBtn = new Button("HOME");
        ospitiBtn = new Button("OSPITI");
        camereBtn = new Button("CAMERE");
        soggiorniBtn = new Button("SOGGIORNI");
        logoutBtn = new Button("LOGOUT");

        Region spazioMenu = new Region();
        VBox.setVgrow(spazioMenu,Priority.ALWAYS);

        menu.getChildren().addAll(homeBtn,ospitiBtn,camereBtn,soggiorniBtn,spazioMenu,logoutBtn);


        // PARTE CENTRALE
        VBox mainContent = new VBox(15);

        // DASHBOARD
        VBox dashboard = new VBox(10);
        dashboard.setPrefHeight(100);
        dashboard.setStyle("-fx-background-color: transparent;");
        dashboard.setAlignment(Pos.CENTER);

        // TITOLO DASHBOARD
        pageTitle = new Label("Home");

        pageSubtitle = new Label("");
        dashboard.getChildren().addAll(pageTitle,pageSubtitle);

        // TOOLBAR
        HBox toolbar = new HBox(10);
        Region toolBarSpacer = new Region();
        toolbar.setPrefHeight(20);
        toolbar.setPadding(new Insets(0,10,0,10));

        // BOTTONI TOOLBAR
        addBtn = new Button("+ Aggiungi");
        editBtn = new Button("✏ Modifica");

        toolbar.getChildren().addAll(addBtn,editBtn,toolBarSpacer);

        editBtn.setVisible(false);
        addBtn.setVisible(false);

        // PARTE DINAMICA
        contentArea = new StackPane();
        contentArea.setPrefHeight(600);

        mainContent.getChildren().addAll(dashboard, toolbar, contentArea);

        menuBtn.setOnAction(_ -> {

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



        // GESTIONE EVENTI

        ospitiBtn.setOnAction(_ -> {

            pageTitle.setText("Ospiti");
            pageSubtitle.setText("Gestione anagrafica e dati degli ospiti");
            editBtn.setVisible(true);
            editBtn.setDisable(true);
            addBtn.setVisible(true);
            addBtn.setDisable(false);
            OspiteView view = new OspiteView(editBtn,addBtn);
            OspiteDAO dao = new OspiteDAO();
            OspiteController controller = new OspiteController(view, dao);
            contentArea.getChildren().setAll(view.getView());
        });

        logoutBtn.setOnAction(_ -> {

            LoginView loginView = new LoginView(stage);
            stage.setScene(new Scene(loginView.getView(), 300, 300));
        });

        camereBtn.setOnAction((ActionEvent _) -> {

            pageTitle.setText("Camere");
            pageSubtitle.setText("Stato e gestione camere");
            addBtn.setVisible(true);
            addBtn.setDisable(false);
            editBtn.setDisable(true);
            editBtn.setVisible(true);
            CameraView view = new CameraView(editBtn,addBtn);
            CameraDAO dao = new CameraDAO();
            CameraController controller = new CameraController(view, dao);
            contentArea.getChildren().setAll(view.getView());
        });

        soggiorniBtn.setOnAction(_ -> {
            pageTitle.setText("Soggiorni");
            pageSubtitle.setText("Visualizzazione e gestione soggiorni");
            addBtn.setVisible(true);
            addBtn.setDisable(false);
            editBtn.setVisible(true);
            editBtn.setDisable(true);
            SoggiornoView view = new SoggiornoView(editBtn,addBtn);
            SoggiornoDAO soggiornoDAO = new SoggiornoDAO();
            OspiteDAO ospiteDAO = new OspiteDAO();
            SoggiornoController controller = new SoggiornoController(view, soggiornoDAO, ospiteDAO);
            contentArea.getChildren().setAll(view.getView());

        });

        homeBtn.setOnAction(_ -> {
            pageTitle.setText("Home");
            pageSubtitle.setText("");
            addBtn.setVisible(false);
            editBtn.setVisible(false);
            contentArea.getChildren().clear();
        });

    }

    // METODI GETTER PER CONTROLLER
    public Stage getStage() { return stage; }
    public Button getMenuBtn() { return menuBtn; }
    public Button getHomeBtn() { return homeBtn; }
    public Button getOspitiBtn() { return ospitiBtn; }
    public Button getCamereBtn() { return camereBtn; }
    public Button getSoggiorniBtn() { return soggiorniBtn; }
    public Button getLogoutBtn() { return logoutBtn; }
    public Button getAddBtn() { return addBtn; }
    public Button getEditBtn() { return editBtn; }
    public Label getPageTitle() { return pageTitle; }
    public Label getPageSubtitle() { return pageSubtitle; }
    public StackPane getContentArea() { return contentArea; }
    public VBox getMenu() { return menu; }
    public BorderPane getView() {
        return root;
    }
}
