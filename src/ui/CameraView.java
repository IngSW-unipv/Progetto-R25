package ui;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import model.Camera;

import java.util.List;

public class CameraView {

    private final StackPane root;
    private final TilePane grid;
    private final PopUpCamera popUpForm;
    private final Button editBtn;
    private final Button addBtn;
    private Camera cameraSelezionata = null; // Terremo traccia del modello dati selezionato
    private VBox cardPrecedentementeSelezionata = null;

    public CameraView(Button editBtn, Button addBtn) {

            // Pannello generale
            root = new StackPane();
            root.setPadding(new Insets(15));

            // Griglia per disporre camere
            grid = new TilePane();

            // Pannello scorrimento camere
            ScrollPane scrollPane = new ScrollPane(grid);

            // Stanziamento popUp per aggiunta/modifica camera
            popUpForm = new PopUpCamera();
            this.editBtn = editBtn;
            this.addBtn = addBtn;
            root.getChildren().addAll(scrollPane, popUpForm);

            // Estetica griglia camere
            grid.setHgap(15);
            grid.setVgap(15);
            grid.setPadding(new Insets(10));

            // Estetica pannello scorrimento camere
            scrollPane.setFitToWidth(true);
            VBox.setVgrow(scrollPane, Priority.ALWAYS);
    }

    // Metodo per generare card di una camera
    private VBox creaCardCamera(Camera camera) {
            VBox card = new VBox(16);
            card.setPrefSize(200, 170);
            card.setAlignment(Pos.CENTER_LEFT); // Allineamento a sinistra più ordinato
            card.setPadding(new Insets(20));

            // Sfondo bianco pulito, bordo grigio sottile (Stile schedario moderno)
            card.setStyle(
                    "-fx-background-color: #FFFFFF; " +
                            "-fx-border-color: #E2E8F0; " +
                            "-fx-border-width: 1.5; " +
                            "-fx-border-radius: 10; " +
                            "-fx-background-radius: 10; " +
                            "-fx-cursor: hand;"
            );

            Label numLabel = new Label("" + camera.getIdCamera());
            numLabel.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: #0F172A;");

            Label tipoLabel = new Label(camera.getTipoCamera().toUpperCase());
            tipoLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #64748B; -fx-font-weight: bold;");

            // Lo STATO diventa un badge elegante con sfondo chiaro e testo colorato (Molto riposante)
            Label statoLabel = new Label(camera.getStato().toUpperCase());
            statoLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 6 12 6 12; -fx-background-radius: 4;");

            switch (camera.getStato().toLowerCase()) {
                case "libera":
                    statoLabel.setStyle(statoLabel.getStyle() + "-fx-background-color: #DCFCE7; -fx-text-fill: #15803D;"); // Verde soft
                    break;
                case "occupata":
                    statoLabel.setStyle(statoLabel.getStyle() + "-fx-background-color: #FEE2E2; -fx-text-fill: #B91C1C;"); // Rosso soft
                    break;
                case "pulizia":
                    statoLabel.setStyle(statoLabel.getStyle() + "-fx-background-color: #FEF3C7; -fx-text-fill: #B45309;"); // Giallo/Arancio soft
                    break;
            }

            card.getChildren().addAll(numLabel, tipoLabel, statoLabel);
            return card;
        }

    // Metodo per popolare griglia con le camere
    public void popolaGriglia(List<Camera> listaCamere) {

        // Pulizia griglia vecchia
        grid.getChildren().clear();

        for (Camera camera : listaCamere) {
            // 1. Generazione card
            VBox card = creaCardCamera(camera);
            grid.getChildren().add(card);

            // 2. Rilevamento click sulla card
            card.setOnMouseClicked(_ -> {
                cameraSelezionata = camera;
                editBtn.setDisable(false);
                if (cardPrecedentementeSelezionata != null) {
                    cardPrecedentementeSelezionata.setStyle("-fx-background-color: #FFFFFF; " +
                            "-fx-border-color: #E2E8F0; " +
                            "-fx-border-width: 1.5; " +
                            "-fx-border-radius: 10; " +
                            "-fx-background-radius: 10; " +
                            "-fx-cursor: hand;");
                }

                card.setStyle("-fx-background-color: #FFFFFF; " +
                        "-fx-border-color: #2563EB; " +
                        "-fx-border-width: 1.5; " +
                        "-fx-border-radius: 10; " +
                        "-fx-background-radius: 10; " +
                        "-fx-cursor: hand;");
                cardPrecedentementeSelezionata = card;
            });
        }
    }

    // Metodi getter per controller
    public Button getEditBtn() { return editBtn; }
    public Button getAddBtn() { return addBtn; }
    public PopUpCamera getPopUpForm() { return popUpForm; }
    public Camera getCameraSelezionata() { return cameraSelezionata; }

    // Metodo per restituire vista
    public StackPane getView() {
            return root;
        }

    }