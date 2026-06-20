package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import atlantafx.base.util.Animations;

import java.util.Objects;

public class LoginView {

    private final HBox root;
    private Stage stage;

    public LoginView(Stage stage) {

        this.stage = stage;
        root = new HBox();
        root.setStyle("-fx-background-color: white;");

        VBox right = new VBox(15);
        right.setPrefWidth(300);
        right.setAlignment(Pos.CENTER);
        right.setPadding(new Insets(10));
        right.setStyle("-fx-background-color: white;");

        // logo
        Image logo = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/logo_small2.png")));
        ImageView logoView = new ImageView(logo);
        logoView.setPreserveRatio(true);
        logoView.setFitWidth(40);


        // titolo
        Label title = new Label("Login");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #7C3AED;");

        // campi input
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(200);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(200);

        Button loginBtn = new Button("Accedi");
        loginBtn.setMaxWidth(200);
        loginBtn.setTranslateY(10);
        loginBtn.setStyle("-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #4C1D95 0%, #7C3AED 100%); -fx-text-fill: white;");

        Label messaggio = new Label();

        // =======================
        // ✅ AZIONE LOGIN
        // =======================
        loginBtn.setOnAction(_ -> {

            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.equals("admin") && password.equals("admin")) {

                MainView mainView = new MainView(stage);

                stage.setScene(new Scene(mainView.getView(), 800, 600));
                stage.setTitle("Hotel Manager");

                // ✅ riabilita resize dopo login
                stage.setResizable(true);

            } else {
                messaggio.setText("Credenziali errate ❌");
                messaggio.setStyle("-fx-text-fill: red;");
                var t = Animations.wobble(messaggio);
                t.play();
            }
        });

        // aggiunta elementi
        right.getChildren().addAll(
                logoView,
                title,
                usernameField,
                passwordField,
                loginBtn,
                messaggio
        );

        // =======================
        // ✅ ROOT
        // =======================
        root.getChildren().addAll(right);
    }

    public HBox getView() {
        return root;
    }
}
