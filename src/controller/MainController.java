package controller;

import dao.CameraDAO;
import dao.OspiteDAO;
import dao.SoggiornoDAO;
import ui.*;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;

public class MainController {

    private final MainView view;

    public MainController(MainView view) {
        this.view = view;
        addListeners();
    }

    private void addListeners() {

        // Gestione apertura/chiusura menu hamburger
        view.getMenuBtn().setOnAction(_ -> {
            VBox menu = view.getMenu();
            boolean isVisible = menu.isManaged();
            menu.setManaged(!isVisible);
            menu.setVisible(!isVisible);
        });

        // Click su HOME
        view.getHomeBtn().setOnAction(_ -> {
            view.getPageTitle().setText("");
            view.getPageSubtitle().setText("");
            view.getAddBtn().setVisible(false);
            view.getEditBtn().setVisible(false);
            view.getContentArea().getChildren().clear();
            view.getContentArea().getChildren().addAll(view.getLogoHome());
        });

        // Click su OSPITI
        view.getOspitiBtn().setOnAction(_ -> {
            view.getPageTitle().setText("Ospiti");
            view.getPageSubtitle().setText("Gestione anagrafica e dati degli ospiti");

            view.getEditBtn().setVisible(true);
            view.getEditBtn().setDisable(true);
            view.getAddBtn().setVisible(true);
            view.getAddBtn().setDisable(false);

            OspiteView ospiteView = new OspiteView(view.getEditBtn(), view.getAddBtn());
            OspiteDAO dao = new OspiteDAO();
            OspiteController controller = new OspiteController(ospiteView, dao);

            view.getContentArea().getChildren().setAll(ospiteView.getView());
        });

        // Click su CAMERE
        view.getCamereBtn().setOnAction(_ -> {
            view.getPageTitle().setText("Camere");
            view.getPageSubtitle().setText("Stato e gestione camere");

            view.getAddBtn().setVisible(true);
            view.getAddBtn().setDisable(false);
            view.getEditBtn().setDisable(true);
            view.getEditBtn().setVisible(true);

            CameraView cameraView = new CameraView(view.getEditBtn(), view.getAddBtn());
            CameraDAO dao = new CameraDAO();
            CameraController controller = new CameraController(cameraView, dao);

            view.getContentArea().getChildren().setAll(cameraView.getView());
        });

        // Click su SOGGIORNI
        view.getSoggiorniBtn().setOnAction(_ -> {
            view.getPageTitle().setText("Soggiorni");
            view.getPageSubtitle().setText("Visualizzazione e gestione soggiorni");

            view.getAddBtn().setVisible(true);
            view.getAddBtn().setDisable(false);
            view.getEditBtn().setVisible(true);
            view.getEditBtn().setDisable(true);

            SoggiornoView soggiornoView = new SoggiornoView(view.getEditBtn(), view.getAddBtn());
            SoggiornoDAO soggiornoDAO = new SoggiornoDAO();
            OspiteDAO ospiteDAO = new OspiteDAO();
            SoggiornoController controller = new SoggiornoController(soggiornoView, soggiornoDAO, ospiteDAO);

            view.getContentArea().getChildren().setAll(soggiornoView.getView());
        });

        // Click su LOGOUT
        view.getLogoutBtn().setOnAction(_ -> {
            LoginView loginView = new LoginView(view.getStage());
            view.getStage().setScene(new Scene(loginView.getView(), 300, 300));
        });
    }
}
