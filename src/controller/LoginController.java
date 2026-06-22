package controller;

import atlantafx.base.util.Animations;
import javafx.scene.Scene;
import ui.LoginView;
import ui.MainView;

public class LoginController {
    private final LoginView view;


    public LoginController(LoginView view) {
        this.view = view;

        addListeners();
    }

    private void addListeners() {

        view.getLoginBtn().setOnAction(_ -> {
            String username = view.getUsernameField().getText();
            String password = view.getPasswordField().getText();

            if (username.equals("admin") && password.equals("admin")) {
                MainView mainView = new MainView(view.getStage());
                MainController mainController = new MainController(mainView);
                view.getStage().setScene(new Scene(mainView.getView(), 800, 600));

                // Riabilita resize dopo login
                view.getStage().setResizable(true);

            } else {
                view.getMesaggio().setText("Credenziali errate ❌");
                view.getMesaggio().setStyle("-fx-text-fill: red;");
                var t = Animations.wobble(view.getMesaggio());
                t.play();
            }
        });
    }
}




