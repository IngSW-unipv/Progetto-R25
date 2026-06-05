package model;

import java.util.Date;

public class Prenotazione {

    // ATTRIBUTI CLASSE
    private int idPrenotazione;
    private Date dataPrenotazione;
    private String statoPrenotazione;
    private int idCliente;

    // COSTRUTTORE
    public Prenotazione(int idPrenotazione, Date dataPrenotazione, String statoPrenotazione, int idCliente) {
        this.idPrenotazione = idPrenotazione;
        this.dataPrenotazione = dataPrenotazione;
        this.statoPrenotazione = statoPrenotazione;
        this.idCliente = idCliente;
    }

    // METODI GET
    public int getIdPrenotazione() {
        return idPrenotazione;
    }
    public Date getDataPrenotazione() {
        return dataPrenotazione;
    }
    public String getStatoPrenotazione() {
        return statoPrenotazione;
    }
    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int id) {
        this.idCliente = id;
    }
}
