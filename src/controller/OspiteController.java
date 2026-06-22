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

        // Chiamata a metodo per gestione eventi
        AddListeners();
    }

    // Metodo per gestione eventi su bottoni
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

                // Inserimento dati nel popup con l'ospite selezionato
                popUpForm.mostraOspite(selezionato);

                // Listener del tasto Salva interno al Pop-Up
                popUpForm.getBtnSalva().setOnAction(_ -> {

                    // Salvataggio modifiche inserite dall'utente nei campi di testo
                    popUpForm.salvaDati();

                    // Recupero Ospite con dati aggiornati
                    Ospite ospiteModificato = popUpForm.getOspiteCorrente();

                    // Modifica dati dell'ospite sul database tramite ospiteDAO
                    ospiteDAO.modificaOspite(ospiteModificato);

                    // Scomparsa popup
                    popUpForm.setVisible(false);

                    // Refresh tabella con dati aggiornati dal DB
                    view.setTabellaDati(ospiteDAO.selectAll());
                });
            }
        });

        // Azione per il tasto Aggiungi
        view.getAddBtn().setOnAction(_ -> {
            PopUpOspite popUp = view.getPopUpForm();
            popUp.  reset();
            popUp.setVisible(true);

            // Click sul pulsante "Salva" del popup
            popUp.getBtnSalva().setOnAction(_ -> {

                // Salvataggio testi inseriti nei TextField
                popUp.salvaDati();

                // Nuovo ospite con dati aggiornati
                Ospite ospiteNuovo = popUp.getOspiteCorrente();

                // Inserimento nuovo ospite nel DB
                ospiteDAO.trovaOinserisciOspite(ospiteNuovo);

                // Chiusura pop-up
                popUp.setVisible(false);

                // Refresh griglia camere con dati aggiornati
                view.setTabellaDati(ospiteDAO.selectAll());
            });
        });
    }
}