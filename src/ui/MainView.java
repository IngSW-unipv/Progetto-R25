package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
    private final Stage stage;

    private final Button menuBtn;
    private final Button homeBtn;
    private final Button ospitiBtn;
    private final Button camereBtn;
    private final Button soggiorniBtn;
    private final Button logoutBtn;
    private final Button addBtn;
    private final Button editBtn;
    private final Label pageTitle;
    private final Label pageSubtitle;
    private final ImageView logoHome;
    private final ImageView logoWhite;
    private final Label userLabel;
    private final HBox toolbar;
    private final HBox topBar;
    private final VBox dashboard;
    private final StackPane contentArea;
    private final VBox menu;

    public MainView(Stage stage) {
        this.stage = stage;

        // TOPBAR
        topBar = new HBox();

        // BOTTONE HAMBURGER
        menuBtn = new Button("☰");

        // LOGO IN ALTO A SINISTRA
        logoWhite = new ImageView(
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/logo_white.png")))
        );

        // SPAZIO VUOTO IN CENTRO
        Region topBarSpacer = new Region();
        HBox.setHgrow(topBarSpacer, Priority.ALWAYS);

        // ETICHETTA PROFILO LOGGATO
        userLabel = new Label("Receptionist");

        topBar.getChildren().addAll(menuBtn, logoWhite, topBarSpacer, userLabel);

        // MENU LATERALE
        menu = new VBox(20);

        // BOTTONI MENU LATERALE
        homeBtn = new Button("HOME");
        ospitiBtn = new Button("OSPITI");
        camereBtn = new Button("CAMERE");
        soggiorniBtn = new Button("SOGGIORNI");
        logoutBtn = new Button("LOGOUT");

        // SPAZIO VUOTO
        Region spazioMenu = new Region();
        VBox.setVgrow(spazioMenu, Priority.ALWAYS);

        menu.getChildren().addAll(homeBtn, ospitiBtn, camereBtn, soggiorniBtn, spazioMenu, logoutBtn);

        // PARTE CENTRALE
        VBox mainContent = new VBox(15);

        // DASHBOARD
        dashboard = new VBox(10);
        dashboard.setPrefHeight(100);

        // TITOLO DASHBOARD
        pageTitle = new Label("");
        pageSubtitle = new Label("");
        dashboard.getChildren().addAll(pageTitle, pageSubtitle);

        // TOOLBAR
        toolbar = new HBox(10);

        // BOTTONI TOOLBAR
        addBtn = new Button("+ Aggiungi");
        editBtn = new Button("✏ Modifica");
        editBtn.setVisible(false);
        addBtn.setVisible(false);
        toolbar.getChildren().addAll(addBtn, editBtn);

        // PARTE DINAMICA
        contentArea = new StackPane();
        logoHome = new ImageView(
                new Image(Objects.requireNonNull(getClass().getResourceAsStream("/logo_big.png")))
        );
        contentArea.getChildren().add(logoHome);

        mainContent.getChildren().addAll(dashboard, toolbar, contentArea);

        root.setTop(topBar);
        root.setLeft(menu);
        root.setCenter(mainContent);

        setGrafica();
    }

    private void setGrafica() {
        root.setStyle("-fx-background-color: #F8FAFC;");

        topBar.setPadding(new Insets(10));
        topBar.setStyle("-fx-background-color: linear-gradient(to right bottom,#1F5FAD, #4A3A8E,#75337F);");
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPrefHeight(40);

        menuBtn.setStyle("-fx-background-color: transparent;" + "-fx-font-size: 18px;"+"-fx-text-fill: white");
        menuBtn.setFocusTraversable(false);

        dashboard.setStyle("-fx-background-color: transparent;");
        dashboard.setAlignment(Pos.CENTER);

        logoWhite.setFitHeight(40);
        logoWhite.setPreserveRatio(true);

        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px;");

        logoHome.setFitHeight(100);
        logoHome.setPreserveRatio(true);

        toolbar.setPrefHeight(20);
        toolbar.setPadding(new Insets(0,10,0,10));

            menu.setStyle(
                    "-fx-background-color: #FFFFFF; " +
                            "-fx-border-color: #E2E8F0; " +
                            "-fx-border-width: 0 1 0 0; " + // Solo una linea sottile a destra per separarlo dal resto
                            "-fx-padding: 24 16 24 16;"
            );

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

        }

    // METODI GETTER PER CONTROLLER
    public Stage getStage() { return stage; }
    public Button getMenuBtn() { return menuBtn; }
    public ImageView getLogoHome() { return logoHome;}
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
