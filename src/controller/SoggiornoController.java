package controller;

import dao.OspiteDAO;
import dao.SoggiornoDAO;
import model.Soggiorno;
import ui.PopUpSoggiorno;
import ui.SoggiornoView;


public class SoggiornoController {

    private final SoggiornoView view;
    private final SoggiornoDAO soggiornoDAO;
    private final OspiteDAO ospiteDAO;

    public SoggiornoController(SoggiornoView view, SoggiornoDAO dao, OspiteDAO ospiteDAO) {
        this.view = view;
        this.soggiornoDAO = dao;
        this.ospiteDAO =ospiteDAO;

        // Inserimento dati nella tabella leggendoli dal DAO
        this.view.setTabellaDati(this.soggiornoDAO.selectAll());

        // Chiamata metodo gestione eventi
        AddListeners();
    }

    // Metodo gestione eventi bottoni
    private void AddListeners() {

        // Listener per la selezione della riga (abilita/disabilita il bottone Modifica)
        view.getTable().getSelectionModel().selectedItemProperty().addListener(
                (_, _, newSelection) -> {
                    boolean selected = newSelection != null;
                    view.getEditBtn().setDisable(!selected);
                }
        );

        // Click su sul tasto Modifica
        view.getEditBtn().setOnAction(_ -> {
            Soggiorno selezionato = view.getTable().getSelectionModel().getSelectedItem();
            if (selezionato != null) {
                PopUpSoggiorno popUpForm = view.getPopUpForm();

                // Comparsa popup con il soggiorno selezionato
                popUpForm.mostraSoggiorno(selezionato);

                // Click sul tasto Salva interno al Pop-Up
                popUpForm.getBtnSalva().setOnAction(_ -> {

                    // Salva modifiche inserite dall'utente nei campi di testo
                    popUpForm.salvaDati();

                    // Creazione soggiorno con dati aggiornati
                    Soggiorno soggiornoModificato = popUpForm.getSoggiornoCorrente();

                    // Salvataggio delle modifiche sul database tramite DAO
                    soggiornoDAO.modificaSoggiorno(soggiornoModificato);

                    // Scomparsa popup
                    popUpForm.setVisible(false);

                    // Refresh tabella con dati aggiornati dal DB
                    view.setTabellaDati(soggiornoDAO.selectAll());
                });
            }
        });

        // Click sul tasto Aggiungi
        view.getAddBtn().setOnAction(_ -> {
            PopUpSoggiorno popUp = view.getPopUpForm();
            popUp.resetTextFields();

            // Istanziamento di un soggiorno con dati vuoti da riempire
            Soggiorno nuovoVuoto = new Soggiorno();
            popUp.mostraSoggiorno(nuovoVuoto);

            popUp.setVisible(true);

            // Click sul pulsante "Salva" del popup soggiorno
            popUp.getBtnSalva().setOnAction(_ -> {

                // Salvataggio dati inseriti dall'utente
                popUp.salvaDati();

                // Nuova soggiorno con dati compilati
                Soggiorno soggiornoNuovo = popUp.getSoggiornoCorrente();

                // Inserimento nuovo soggiorno nel DB
                soggiornoDAO.aggiungiSoggiorno(soggiornoNuovo);

                // Chiusura pop-up
                popUp.setVisible(false);

                // Refresh griglia camere con dati aggiornati
                view.setTabellaDati(soggiornoDAO.selectAll());
            });

            // Click sul tasto aggiungi ospite dentro al popup
            popUp.getBtnAggiungiOspite().setOnAction(_ -> {
                String nomeOspite = popUp.getTxtNuovoOspite().getText().trim();
                if (!nomeOspite.isEmpty()) {
                    popUp.getElencoOspiti().getItems().add(nomeOspite); // Aggiunta ospite alla viewlist
                }


            });



        });
    }

}