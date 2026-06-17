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
    private String telefono;
    private String email;


    // COSTRUTTORE CLASSE
    public Cliente (int idCliente, String nome, String cognome, String telefono) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cognome = cognome;
        this.telefono = telefono;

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
    public String getTelefono() {
        return telefono;
    }
    public String getEmail() {
        return email;
    }

    // METODI SET
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setLuogoNascita(String luogoNascita) {
        this.luogoNascita = luogoNascita;
    }
    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }
    public void setGenere(String genere) {
        this.genere = genere;
    }
    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setDataNascita(Date dataNascita) {
        this.dataNascita = dataNascita;
    }
    public void setNumeroID(String numeroID) {
        this.numeroID = numeroID;
    }
    public void setTipoID(String tipoID) {
        this.tipoID = tipoID;
    }
    public void setEnteID(String enteID) {
        this.enteID = enteID;
    }

    public void tostring() {
        System.out.println("Cliente" + " " + idCliente + " " + nome + " " + cognome);
    }

}
