package ui;

import atlantafx.base.theme.Styles;
import dao.CameraDAO;
import dao.ClienteDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import model.Camera;
import model.Cliente;

import java.util.List;

public class CameraView {
        private VBox root;
        private VBox cardSelezionata = null; // Terremo traccia del VBox (rettangolo) selezionato
        private Camera cameraSelezionata = null; // Terremo traccia del modello dati selezionato

    public CameraView(Button editBtn, Button deleteBtn) {
            root = new VBox(15);
            root.setPadding(new Insets(15));

            // 1. Griglia per disporre i rettangoli
            TilePane grid = new TilePane();
            grid.setHgap(15);
            grid.setVgap(15);
            grid.setPadding(new Insets(10));

            // 2. ScrollPane per gestire tante camere responsive
            ScrollPane scrollPane = new ScrollPane(grid);
            scrollPane.setFitToWidth(true);
            VBox.setVgrow(scrollPane, Priority.ALWAYS);

            // 3. Recupero dati dal DAO
            CameraDAO dao = new CameraDAO();
            List<Camera> listaCamere = dao.selectAll();

            // 4. Popoliamo la griglia usando il metodo helper
            for (Camera camera : listaCamere) {
                VBox card = creaCardCamera(camera);
                grid.getChildren().add(card);
            }

            root.getChildren().add(scrollPane);
        }

        /**
         * Metodo helper per generare il rettangolo arrotondato della camera
         */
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

        private void deselezionaTutto(Button editBtn, Button deleteBtn) {
            if (cardSelezionata != null) {
                cardSelezionata.setStyle(cardSelezionata.getStyle());
            }
            cardSelezionata = null;
            cameraSelezionata = null;
            editBtn.setDisable(true);
            deleteBtn.setDisable(true);
        }

        public VBox getView() {
            return root;
        }
    }