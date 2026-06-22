package ui;

import atlantafx.base.theme.Styles;
import controller.LoginController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class OpenView {

    private final HBox root;


    public OpenView(Stage stage) {

        root = new HBox();
        root.setStyle("-fx-background-color: white;");

        VBox vbox = new VBox();
        vbox.setPrefWidth(300);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(10,10,10,0));

        Image logo = new Image(getClass().getResourceAsStream("/logo_big.png"));
        ImageView logoView = new ImageView(logo);
        logoView.setFitWidth(300);
        logoView.setPreserveRatio(true);
        logoView.setTranslateY(-40);
        logoView.setTranslateX(15);

        vbox.getChildren().add(logoView);

        Button enterBtn = new Button("Entra");
        enterBtn.setAlignment(Pos.CENTER);
        enterBtn.setPrefWidth(200);
        enterBtn.getStyleClass().add(Styles.BUTTON_OUTLINED);

        enterBtn.setOnAction(_ -> {

                LoginView loginView = new LoginView(stage);
                LoginController loginController = new LoginController(loginView);
                stage.setScene(new Scene(loginView.getView(), 300, 300));
            });

        vbox.getChildren().add(enterBtn);
        root.getChildren().add(vbox);
    }

    public HBox getView () {
        return root;
    }
}
