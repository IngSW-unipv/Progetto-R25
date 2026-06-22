package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Soggiorno {

    // ATTRIBUTI CLASSE
    private int idSoggiorno;
    private LocalDate dataCheckIn;
    private LocalDate dataCheckOut;
    private LocalDate dataPrenotazione;
    private double importoTotale;
    private String stato;
    private Camera camera;
    private Ospite titolarePrenotazione;
    private List<Ospite> ospitiEffettivi;


    // COSTRUTTORE
    public Soggiorno() {
        this.ospitiEffettivi = new ArrayList<>();
    }

    public Soggiorno(int idSoggiorno, LocalDate dataPrenotazione, LocalDate dataCheckIn, LocalDate dataCheckOut, Camera camera, Ospite titolarePrenotazione, String stato, double importoTotale) {
        this.idSoggiorno = idSoggiorno;
        this.dataPrenotazione = dataPrenotazione;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.camera = camera;
        this.titolarePrenotazione = titolarePrenotazione;
        this.importoTotale = importoTotale;
        this.stato = stato;
    }

    // METODI GET
    public int getIdSoggiorno() {
        return idSoggiorno;
    }
    public LocalDate getDataCheckIn() {
        return dataCheckIn;
    }
    public LocalDate getDataCheckOut() {
        return dataCheckOut;
    }
    public double getImportoTotale() {
        return importoTotale;
    }
    public LocalDate getDataPrenotazione() {
        return dataPrenotazione;
    }
    public String getStato() {
        return stato;
    }
    public Camera getcamera() {
        return camera;
    }
    public Ospite getTitolarePrenotazione() {
        return titolarePrenotazione;
    }
    public List<Ospite> getOspitiEffettivi() {
        return ospitiEffettivi;
    }

    // METODI SET
    public void setIdSoggiorno(int idSoggiorno) {
        this.idSoggiorno = idSoggiorno;
    }
    public void setDataCheckIn(LocalDate dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
    }
    public void setStato(String stato) {
        this.stato = stato;
    }
    public void setDataCheckOut(LocalDate dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }
    public void setDataPrenotazione(LocalDate dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }
    public void setImportoTotale(Double importoTotale) {
        this.importoTotale = importoTotale;
    }
    public void setcamera(Camera camera) {
        this.camera = camera;
    }
    public void setNumeroCamera(int numeroCamera) {
        // Se l'oggetto camera è null, dobbiamo prima crearlo!
        if (this.camera == null) {
            this.camera = new Camera();
        }

        // Ora puoi impostare l'ID in tutta sicurezza
        this.camera.setIdCamera(numeroCamera);
    }
    public void setTitolarePrenotazione(Ospite titolarePrenotazione) {
        if (this.titolarePrenotazione == null) {
            this.titolarePrenotazione = new Ospite();
        }

        this.titolarePrenotazione = titolarePrenotazione;
    }
    public void setNomeTitolarePrenotazione(String nome) {
        if (this.titolarePrenotazione == null) {
            this.titolarePrenotazione = new Ospite();
        }

        this.titolarePrenotazione.setNome(nome);
    }
    public void setCognomeTitolarePrenotazione(String cognome) {
        if (this.titolarePrenotazione == null) {
            this.titolarePrenotazione = new Ospite();
        }

        this.titolarePrenotazione.setCognome(cognome);
    }
    public void setDataNascitaTitolarePrenotazione(LocalDate dataNascita) {
        if (this.titolarePrenotazione == null) {
            this.titolarePrenotazione = new Ospite();
        }

        this.titolarePrenotazione.setDataNascita(dataNascita);
    }
    public void setOspitiEffettivi(List<Ospite> ospitiEffettivi) {
        this.ospitiEffettivi = ospitiEffettivi;
    }



}
