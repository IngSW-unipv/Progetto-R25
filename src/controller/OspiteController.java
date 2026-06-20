package controller;

import dao.OspiteDAO;
import model.Ospite;
import ui.OspiteView;
import ui.PopUpOspite;

public class OspiteController {

    private final OspiteView view;
    private final OspiteDAO ospiteDAO;

    public OspiteController(OspiteView view, OspiteDAO dao) {
        this.view = view;
        this.ospiteDAO = dao;

        // Inizializza i dati nella tabella leggendoli dal DAO
        this.view.setTabellaDati(this.ospiteDAO.selectAll());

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
            Ospite selezionato = view.getTable().getSelectionModel().getSelectedItem();
            if (selezionato != null) {
                PopUpOspite popUpForm = view.getPopUpForm();

                // Popoliamo la sotto-finestra con l'ospite selezionato
                popUpForm.mostraOspite(selezionato);

                // Listener del tasto Salva interno al Pop-Up
                popUpForm.getBtnSalva().setOnAction(_ -> {

                    // Applica le modifiche inserite dall'utente nei campi di testo
                    popUpForm.salvaDati();

                    // Recupera l'oggetto Ospite aggiornato
                    Ospite ospiteModificato = popUpForm.getOspiteCorrente();

                    // Operazione sul database tramite DAO
                    ospiteDAO.modificaOspite(ospiteModificato);

                    // Ripristino dello stato visivo
                    popUpForm.setVisible(false);

                    // Rinfresca la tabella prendendo i dati freschi dal DB
                    view.setTabellaDati(ospiteDAO.selectAll());
                });
            }
        });

        // Azione per il tasto Aggiungi (Pronta per quando gestirai l'inserimento)
        view.getAddBtn().setOnAction(_ -> {
            PopUpOspite popUp = view.getPopUpForm();
            popUp.  reset();
            popUp.setVisible(true);

            // Click sul pulsante "Salva" camera
            popUp.getBtnSalva().setOnAction(_ -> {

                // Salvataggio testi inseriti nei TextField
                popUp.salvaDati();

                // Nuova camera con dati compilati
                Ospite ospiteNuovo = popUp.getOspiteCorrente();

                // Inserimento nuova camera nel DB
                ospiteDAO.inserisciOspite(ospiteNuovo);

                // Chiusura pop-up
                popUp.setVisible(false);

                // Refresh griglia camere con dati aggiornati
                view.setTabellaDati(ospiteDAO.selectAll());
            });
        });
    }
}