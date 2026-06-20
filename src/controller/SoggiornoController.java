package controller;

import dao.SoggiornoDAO;
import model.Soggiorno;
import ui.PopUpSoggiorno;
import ui.SoggiornoView;

public class SoggiornoController {

    private final SoggiornoView view;
    private final SoggiornoDAO dao;

    public SoggiornoController(SoggiornoView view, SoggiornoDAO dao) {
        this.view = view;
        this.dao = dao;

        // Inizializza i dati nella tabella leggendoli dal DAO
        this.view.setTabellaDati(this.dao.selectAll());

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
                    dao.modificaSoggiorno(soggiornoModificato);

                    // Ripristino dello stato visivo
                    popUpForm.setVisible(false);

                    // Rinfresca la tabella prendendo i dati freschi dal DB
                    view.setTabellaDati(dao.selectAll());
                });
            }
        });

        // Azione per il tasto Aggiungi (Pronta per quando gestirai l'inserimento)
        view.getAddBtn().setOnAction(_ -> {
            // Logica analoga per l'inserimento di un nuovo record...
        });
    }

}