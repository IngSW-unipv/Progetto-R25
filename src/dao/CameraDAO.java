package dao;

import db.DBConnection;
import model.Camera;

import java.sql.*;
import java.util.ArrayList;

public class CameraDAO {

    private String schema;
    private Connection conn;

    public CameraDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Camera> selectAll() {
        ArrayList<Camera> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "SELECT * from camera";
            rs1 = st1.executeQuery(query);

            while (rs1.next()) {
                Camera c = new Camera();
                c.setIdCamera(rs1.getInt(1));
                c.setTipoCamera(rs1.getString(2));
                c.setPrezzoNotte(rs1.getDouble(3));
                c.setNumeroOspiti(rs1.getInt(4));
                c.setStato(rs1.getString(5));
                result.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
        return result;
    }

    public void inserisciCamera (Camera c) {
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO camera (id_camera, tipo, prezzo_notte, numero_ospiti, stato) VALUES (" +
                    c.getIdCamera() + ", " + "'" + c.getTipoCamera() + "', " +
                    c.getPrezzoNotte() + ", " + c.getNumeroOspiti() + "," + "'" + c.getStato() + "'" + ")";
            st1.executeUpdate(query);
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void eliminaCamera (int id) {
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "DELETE FROM camera WHERE id_camera = " + id;
            st1.executeUpdate(query);
        }    catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void modificaCamera (Camera camera) {
        String sql = "UPDATE camera SET tipo = ?, prezzo_notte = ?, numero_ospiti = ?, stato = ? WHERE id_camera = ?;";
        conn = DBConnection.startConnection(conn,schema);
        PreparedStatement pstmt;
        ResultSet rs1;

        // Ipotizzando che tu abbia una classe per gestire la connessione (es. DatabaseConnection)
        try {

            pstmt = conn.prepareStatement(sql);

            // Impostiamo i parametri nell'ordine esatto in cui compaiono nella query SQL
            pstmt.setString(1, camera.getTipoCamera());
            pstmt.setDouble(2, camera.getPrezzoNotte());
            pstmt.setInt(3, camera.getNumeroOspiti());
            pstmt.setString(4, camera.getStato());

            // L'ultimo parametro è l'ID usato nella clausola WHERE
            pstmt.setInt(5, camera.getIdCamera());

            // Eseguiamo l'aggiornamento nel database
            int righeCoinvolte = pstmt.executeUpdate();

            if (righeCoinvolte > 0) {
                System.out.println("Camera modificata con successo nel DB!");

            }

        } catch (SQLException e) {
            System.err.println("Errore durante la modifica della camera: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
