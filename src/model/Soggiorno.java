package model;

import java.util.Date;

public class Soggiorno {

    // ATTRIBUTI CLASSE
    private int idSoggiorno;
    private Date dataCheckIn;
    private Date dataCheckOut;
    private double importoTotale;

    // COSTRUTTORE
    public Soggiorno(Date dataCheckIn, Date dataCheckOut, double importoTotale) {
        this.idSoggiorno = idSoggiorno;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.importoTotale = importoTotale;
    }

    // METODI GET
    public int getIdSoggiorno() {
        return idSoggiorno;
    }
    public Date getDataCheckIn() {
        return dataCheckIn;
    }
    public Date getDataCheckOut() {
        return dataCheckOut;
    }
    public double getImportoTotale() {
        return importoTotale;
    }

    public void setIdSoggiorno(int idSoggiorno) {
        this.idSoggiorno = idSoggiorno;
    }

}
