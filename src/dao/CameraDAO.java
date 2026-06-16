package dao;

import db.DBConnection;
import model.Camera;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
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
                Camera c = new Camera(rs1.getInt(1), rs1.getString(2), rs1.getDouble(3), rs1.getInt(4), rs1.getString(5));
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
            String query =  "INSERT INTO camera (id_camera, tipo, prezzo_notte) VALUES (" +
                    "'" + c.getIdCamera() + "', " + "'" + c.getTipoCamera() + "', " +
                    "'" + c.getPrezzoNotte() + "')";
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

}
