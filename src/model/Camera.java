package model;

public class Camera {

    // ATTRIBUTI CLASSE
    private int idCamera;
    private String tipoCamera;
    private double prezzoNotte;

    // COSTRUTTORE
    public Camera(int idCamera, String tipoCamera, double prezzoNotte) {
        this.idCamera = idCamera;
        this.tipoCamera = tipoCamera;
        this.prezzoNotte = prezzoNotte;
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

}
