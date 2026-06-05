package model;

import java.util.Date;

public class Cliente {

    // ATTRIBUTI CLASSE
    private int idCliente;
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
    private String cellulare;
    private String email;


    // COSTRUTTORE CLASSE
    public Cliente (String nome, String cognome, String cellulare) {
        this.nome = nome;
        this.cognome = cognome;
        this.cellulare = cellulare;
    }

    // METODI GET
    public int getIdCliente() {
        return idCliente;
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
    public String getCellulare() {
        return cellulare;
    }
    public String getEmail() {
        return email;
    }

    // METODI SET
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String tostring() {
        return "Cliente" + " " + idCliente + " " + nome + " " + cognome;
    }

}
