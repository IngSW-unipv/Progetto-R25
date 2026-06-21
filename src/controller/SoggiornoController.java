package controller;

import dao.OspiteDAO;
import dao.SoggiornoDAO;
import model.Camera;
import model.Soggiorno;
import model.Ospite;
import ui.PopUpCamera;
import ui.PopUpSoggiorno;
import ui.SoggiornoView;

import java.util.ArrayList;
import java.util.List;

public class SoggiornoController {

    private final SoggiornoView view;
    private final SoggiornoDAO soggiornoDAO;
    private final OspiteDAO ospiteDAO;

    public SoggiornoController(SoggiornoView view, SoggiornoDAO dao, OspiteDAO ospiteDAO) {
        this.view = view;
        this.soggiornoDAO = dao;
        this.ospiteDAO =ospiteDAO;

        // Inizializza i dati nella tabella leggendoli dal DAO
        this.view.setTabellaDati(this.soggiornoDAO.selectAll());

        // Invoca il setup dei listener grafici (Proprio come nel CameraController)
        AddListeners();
    }

    private void AddListeners() {
        // Listener per la selezione della riga (abilita/disabilita il bottone Modifica)
        view.getTable().getSelectionModel().selectedItemProperty().addListener(
                (_, oldSelection, newSelection) -> {
                    boolean selected = newSelection != null;
                    view.getEditBtn().setDisable(!selected);
                }
        );

        // Azione alla pressione del tasto Modifica
        view.getEditBtn().setOnAction(_ -> {
            Soggiorno selezionato = view.getTable().getSelectionModel().getSelectedItem();
            if (selezionato != null) {
                PopUpSoggiorno popUpForm = view.getPopUpForm();

                // Popoliamo la sotto-finestra con l'ospite selezionato
                popUpForm.mostraSoggiorno(selezionato);

                // Listener del tasto Salva interno al Pop-Up
                popUpForm.getBtnSalva().setOnAction(_ -> {

                    // Applica le modifiche inserite dall'utente nei campi di testo
                    popUpForm.salvaDati();

                    // Recupera l'oggetto Ospite aggiornato
                    Soggiorno soggiornoModificato = popUpForm.getSoggiornoCorrente();

                    // Operazione sul database tramite DAO
                    soggiornoDAO.modificaSoggiorno(soggiornoModificato);

                    // Ripristino dello stato visivo
                    popUpForm.setVisible(false);

                    // Rinfresca la tabella prendendo i dati freschi dal DB
                    view.setTabellaDati(soggiornoDAO.selectAll());
                });
            }
        });

        // Azione per il tasto Aggiungi (Pronta per quando gestirai l'inserimento)
        view.getAddBtn().setOnAction(_ -> {
            PopUpSoggiorno popUp = view.getPopUpForm();
            popUp.setVisible(true);

            // Click sul pulsante "Salva" camera
            popUp.getBtnSalva().setOnAction(_ -> {

                // Salvataggio testi inseriti nei TextField
                popUp.salvaDati();

                // Nuova camera con dati compilati
                Soggiorno soggiornoNuovo = popUp.getSoggiornoCorrente();

                // Inserimento nuova camera nel DB
                soggiornoDAO.aggiungiSoggiorno(soggiornoNuovo);

                // Chiusura pop-up
                popUp.setVisible(false);

                // Refresh griglia camere con dati aggiornati
                view.setTabellaDati(soggiornoDAO.selectAll());
            });

            popUp.getBtnAggiungiOspite().setOnAction(_ -> {
                String nomeOspite = popUp.getTxtNuovoOspite().getText().trim();
                if (!nomeOspite.isEmpty()) {
                    popUp.getElencoOspiti().getItems().add(nomeOspite); // Aggiunge visivamente alla ListView!
                    popUp.resetTxtNuovoOspite();
                }


            });



        });
    }

}