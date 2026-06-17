package ui;

import atlantafx.base.controls.Card;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import model.Camera;
import model.Cliente;

import java.util.List;

public class CameraView {
        private StackPane root;
        private VBox cardSelezionata = null; // Terremo traccia del VBox (rettangolo) selezionato
        private Camera cameraSelezionata = null; // Terremo traccia del modello dati selezionato
        private VBox cardPrecedentementeSelezionata = null;

    public CameraView(Button editBtn, Button addBtn) {
            root = new StackPane();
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

            popolaGriglia(grid, editBtn);


        PopUpCamera popUpForm = new PopUpCamera();

            root.getChildren().addAll(scrollPane, popUpForm);

        editBtn.setOnAction(e -> {
            if (cameraSelezionata != null) {
                System.out.println("Il codice arriva");
                popUpForm.mostraCamera(cameraSelezionata);

                popUpForm.getBtnSalva().setOnAction(ev -> {

                    // Questo blocco di codice verrà eseguito SOLO quando il receptionist
                    // premerà fisicamente "Salva" nel pop-up!

                    popUpForm.salvaDati();

                    CameraDAO cameraDAO = new CameraDAO();

                    // Recuperiamo il cliente aggiornato con i nuovi testi inseriti nei TextField
                    Camera cameraModificata = popUpForm.getCameraCorrente();

                    // Inviamo le modifiche al DB
                    cameraDAO.modificaCamera(cameraModificata);

                    // Chiudiamo il pop-up
                    popUpForm.setVisible(false);

                    // Aggiorniamo la tabella (che ora leggerà i dati modificati in memoria!)
                    grid.getChildren().clear();
                    popolaGriglia(grid,editBtn);
                });
            }
        });

        addBtn.setOnAction(e -> {
            popUpForm.reset();

            popUpForm.setVisible(true);

            popUpForm.getBtnSalva().setOnAction(ev -> {

                // Questo blocco di codice verrà eseguito SOLO quando il receptionist
                // premerà fisicamente "Salva" nel pop-up!

                popUpForm.salvaDati();

                CameraDAO cameraDAO = new CameraDAO();

                // Recuperiamo il cliente aggiornato con i nuovi testi inseriti nei TextField
                Camera cameraNuova = popUpForm.getCameraCorrente();

                // Inviamo le modifiche al DB
                cameraDAO.inserisciCamera(cameraNuova);

                // Chiudiamo il pop-up
                popUpForm.setVisible(false);

                // Aggiorniamo la tabella (che ora leggerà i dati modificati in memoria!)
                grid.getChildren().clear();
                popolaGriglia(grid,editBtn);
            });

        });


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

    private void popolaGriglia(TilePane grid, Button editBtn) {

        CameraDAO cameraDAO = new CameraDAO();
        List<Camera> listaCamere = cameraDAO.selectAll();

        for (Camera camera : listaCamere) {
            // 1. Generi la card grafica usando il metodo che abbiamo fatto all'inizio
            VBox card = creaCardCamera(camera);
            grid.getChildren().add(card);

            // 2. CODICE PER RILEVARE IL SELEZIONAMENTO: Agganci l'evento di click alla card
            card.setOnMouseClicked(e -> {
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

        public StackPane getView() {
            return root;
        }
    }