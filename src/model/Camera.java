package model;

public class Camera {

    // ATTRIBUTI CLASSE
    private int idCamera;
    private String tipoCamera;
    private double prezzoNotte;
    private int numeroOspiti;
    private String stato;

    // COSTRUTTORE
    public Camera(int idCamera, String tipoCamera, double prezzoNotte, int numeroOspiti, String stato) {
        this.idCamera = idCamera;
        this.tipoCamera = tipoCamera;
        this.prezzoNotte = prezzoNotte;
        this.numeroOspiti = numeroOspiti;
        this.stato = stato;
    }

    // METODI GET
    public int getIdCamera() {
        return idCamera;
    }
    public String getTipoCamera() {
        return tipoCamera;
    }
    public double getPrezzoNotte() {
        return prezzoNotte;
    }
    public int getNumeroOspiti() {
        return numeroOspiti;
    }
    public String getStato() {
        return stato;
    }

    //METODI SET
    public void setIdCamera(int idCamera) {
        this.idCamera = idCamera;
    }
    public void setTipoCamera(String tipoCamera) {
        this.tipoCamera = tipoCamera;
    }
    public void setPrezzoNotte(double prezzoNotte) {
        this.prezzoNotte = prezzoNotte;
    }
    public void  setNumeroOspiti(int numeroOspiti) {
        this.numeroOspiti = numeroOspiti;
    }
    public void setStato(String stato) {
        this.stato = stato;
    }
}
