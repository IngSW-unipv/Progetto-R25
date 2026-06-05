package model;

import java.util.Date;

public class Ospite {

    // ATTRIBUTI CLASSE
    private int idOspite;
    private String nome;
    private String cognome;
    private String genere;
    private String codiceFiscale;
    private Date dataNascita;
    private String luogoNascita;
    private String indirizzo;
    private String tipoID;
    private String numeroID;
    private String enteID;

    // COSTRUTTORE CLASSE
    public Ospite(String nome, String cognome)  {
        this.nome = nome;
        this.cognome = cognome;
    }

    // METODI GET
    public int getIdOspite() {
        return idOspite;
    }
    public String getNome() {
        return nome;
    }
    public String getCognome() {
        return cognome;
    }
    public String getGenere() {
        return genere;
    }
    public String getCodiceFiscale() {
        return codiceFiscale;
    }
    public Date getDataNascita() {
        return dataNascita;
    }
    public String getLuogoNascita() {
        return luogoNascita;
    }
    public String  getIndirizzo() {
        return indirizzo;
    }
    public String getTipoID() {
        return tipoID;
    }
    public String getNumeroID() {
        return numeroID;
    }
    public String getEnteID() {
        return enteID;
    }

    // METODI SET
    public void setIdOspite(int idOspite) {
        this.idOspite = idOspite;
    }

    public String tostring() {
        return "Ospite" + " " + idOspite + " " + nome + " " + cognome;
    }
}
