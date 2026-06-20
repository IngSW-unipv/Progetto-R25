package model;

import java.time.LocalDate;

public class Soggiorno {

    // ATTRIBUTI CLASSE
    private int idSoggiorno;
    private LocalDate dataCheckIn;
    private LocalDate dataCheckOut;
    private LocalDate dataPrenotazione;
    private double importoTotale;
    private String stato;
    private int numCamera;
    private String titolarePrenotazione;



    // COSTRUTTORE
    public Soggiorno() {}

    public Soggiorno(int idSoggiorno, LocalDate dataPrenotazione, LocalDate dataCheckIn, LocalDate dataCheckOut, int numCamera, String titolarePrenotazione, String stato, double importoTotale) {
        this.idSoggiorno = idSoggiorno;
        this.dataPrenotazione = dataPrenotazione;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.numCamera = numCamera;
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
    public int getNumCamera() {
        return numCamera;
    }
    public String getTitolarePrenotazione() {
        return titolarePrenotazione;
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
    public  void setDataCheckOut(LocalDate dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }
    public void setDataPrenotazione(LocalDate dataPrenotazione) {
        this.dataPrenotazione = dataPrenotazione;
    }
    public void setImportoTotale(Double importoTotale) {
        this.importoTotale = importoTotale;
    }
    public void setNumCamera(int camera) {
        this.numCamera = camera;
    }
    public void setTitolarePrenotazione(String titolarePrenotazione) {
        this.titolarePrenotazione= titolarePrenotazione;
    }



}
