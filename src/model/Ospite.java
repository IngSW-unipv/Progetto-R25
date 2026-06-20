package model;

import java.time.LocalDate;

public class Ospite {

    // ATTRIBUTI CLASSE
    private int idOspite;
    private String nome;
    private String cognome;
    private String genere;
    private String codiceFiscale;
    private LocalDate dataNascita;
    private String indirizzo;
    private String tipoDocumento;
    private String numeroDocumento;
    private String stato;
    private String telefono;
    private String email;


    // COSTRUTTORE CLASSE
    public Ospite () {
    }

    public Ospite (int idOspite, String nome, String cognome, String genere, String codiceFiscale, LocalDate dataNascita, String indirizzo, String tipoDocumento, String numeroDocumento, String stato, String telefono, String email) {
        this.idOspite = idOspite;
        this.nome = nome;
        this.cognome = cognome;
        this.genere = genere;
        this.codiceFiscale = codiceFiscale;
        this.dataNascita = dataNascita;
        this.indirizzo = indirizzo;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.stato = stato;
        this.telefono = telefono;
        this.email = email;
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
    public LocalDate getDataNascita() {
        return dataNascita;
    }
    public String  getIndirizzo() {
        return indirizzo;
    }
    public String getTipoDocumento() {
        return tipoDocumento;
    }
    public String getNumeroDocumento() {
        return numeroDocumento;
    }
    public String getStato() {
        return stato;
    }
    public String getTelefono() {
        return telefono;
    }
    public String getEmail() {
        return email;
    }

    // METODI SET
    public void setIdOspite(int idOspite) {
        this.idOspite = idOspite;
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
    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }
    public void setGenere(String genere) {
        this.genere = genere;
    }
    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }
    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public void setNumeroDocumento(String numeroID) {
        this.numeroDocumento = numeroID;
    }
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    public void setStato(String stato) {
        this.stato = stato;
    }

    public void tostring() {
        System.out.println(idOspite + " " + nome + " " + cognome);
    }

}
