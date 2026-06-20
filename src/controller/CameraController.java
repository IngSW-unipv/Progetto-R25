package controller;

import dao.CameraDAO;
import model.Camera;
import ui.CameraView;
import ui.PopUpCamera;

public class CameraController {
    private final CameraView view;
    private final CameraDAO cameraDAO;

    public CameraController(CameraView view, CameraDAO cameraDAO) {
        this.view = view;
        this.cameraDAO = cameraDAO;
        this.view.popolaGriglia(cameraDAO.selectAll());
        addListeners();
    }

    private void addListeners() {

        // Codice eseguito quando click su aggiungi camera
        view.getAddBtn().setOnAction(_ -> {
            PopUpCamera popUp = view.getPopUpForm();
            popUp.reset();
            popUp.setVisible(true);

            // Click sul pulsante "Salva" camera
            popUp.getBtnSalva().setOnAction(_ -> {

                // Salvataggio testi inseriti nei TextField
                popUp.salvaDati();

                // Nuova camera con dati compilati
                Camera cameraNuova = popUp.getCameraCorrente();

                // Inserimento nuova camera nel DB
                cameraDAO.inserisciCamera(cameraNuova);

                // Chiusura pop-up
                popUp.setVisible(false);

                // Refresh griglia camere con dati aggiornati
                view.popolaGriglia(cameraDAO.selectAll());
            });
        });

        // Codice eseguito quando click su modifica camera
        view.getEditBtn().setOnAction(_ -> {

            // Camera selezionata nella View con il click mouse
            Camera selezionata = view.getCameraSelezionata();

            if (selezionata != null) {
                // Apertura pop-up compilato con dati camera
                PopUpCamera popUp = view.getPopUpForm();
                popUp.mostraCamera(selezionata);

                // Codice eseguito con click su "Salva" pop-up
                popUp.getBtnSalva().setOnAction(_ -> {

                    // Salvataggio dati inseriti nei TextFields
                    popUp.salvaDati();

                    // Creazione camera modificata
                    Camera cameraModificata = popUp.getCameraCorrente();

                    // Salvataggio camera modificata nel DB
                    cameraDAO.modificaCamera(cameraModificata);

                    // Chiusura pop-up
                    popUp.setVisible(false);

                    // Refresh griglia camere con dati aggiornati
                    view.popolaGriglia(cameraDAO.selectAll());

                });
            }
        });

    }
}