
package ui;

import atlantafx.base.theme.CupertinoLight;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        Application.setUserAgentStylesheet(new CupertinoLight().getUserAgentStylesheet());

        OpenView openView = new OpenView(stage);

        Scene scene = new Scene(openView.getView(), 300, 300);

        stage.setTitle(" Hotel Manager");
        Image icon = new Image(getClass().getResourceAsStream("/logo_small2.png"));
        stage.getIcons().add(icon);

        stage.setScene(scene);

        stage.setResizable(false);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
