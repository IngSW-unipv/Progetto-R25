package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Objects;

public class LoginView {

    private final HBox root;
    private final Stage stage;
    private final VBox loginPanel;
    private final Button loginBtn;
    private final Label title;
    private final TextField usernameField;
    private final PasswordField passwordField;
    private final Label messaggio;
    private final ImageView logoView;

    public LoginView(Stage stage) {

        this.stage = stage;
        root = new HBox();

        // Pannello login
        loginPanel = new VBox(15);

        // Logo
        logoView = new ImageView(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/logo_small2.png"))));

        // Titolo
        title = new Label("Login");

        // Campo username
        usernameField = new TextField();

        // Campo password
        passwordField = new PasswordField();

        // Bottone Login
        loginBtn = new Button("Accedi");

        // Messaggio credenziali errate
        messaggio = new Label();

        // Aggiunta elementi a pannello login
        loginPanel.getChildren().addAll(
                logoView,
                title,
                usernameField,
                passwordField,
                loginBtn,
                messaggio
        );

        // Aggiunta pannello login a finestra
        root.getChildren().addAll(loginPanel);

        setGrafica();
    }

    private void setGrafica() {
        root.setStyle("-fx-background-color: white;");

        loginPanel.setPrefWidth(300);
        loginPanel.setAlignment(Pos.CENTER);
        loginPanel.setPadding(new Insets(10));
        loginPanel.setStyle("-fx-background-color: white;");

        logoView.setPreserveRatio(true);
        logoView.setFitWidth(40);

        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #7C3AED;");

        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(200);

        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(200);

        loginBtn.setMaxWidth(200);
        loginBtn.setTranslateY(10);
        loginBtn.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #4C1D95 0%, #7C3AED 100%); -fx-text-fill: white;");


    }

    // METODI GETTER PER CONTROLLER
    public Button getLoginBtn() {
        return loginBtn;
    }
    public TextField getUsernameField() {
        return usernameField;
    }
    public PasswordField getPasswordField() {
        return passwordField;
    }
    public Stage getStage() {
        return stage;
    }
    public Label getMesaggio() {
        return messaggio;
    }
    public HBox getView() {
        return root;
    }
}
