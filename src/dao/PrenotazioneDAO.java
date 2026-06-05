package dao;

import db.DBConnection;
import model.Camera;
import model.Prenotazione;

import java.sql.*;
import java.util.ArrayList;

public class PrenotazioneDAO {

    private String schema;
    private Connection conn;

    public PrenotazioneDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Prenotazione> selectAll() {
        ArrayList<Prenotazione> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "SELECT * from prenotazione";
            rs1 = st1.executeQuery(query);

            while (rs1.next()) {
                Prenotazione p = new Prenotazione(rs1.getInt(1), rs1.getDate(2), rs1.getString(3),rs1.getInt(4));
                result.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
        return result;
    }

    public void inserisciPrenotazione(Prenotazione p) {

        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO prenotazione (data_prenotazione, stato, id_cliente) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setDate(1, (Date) p.getDataPrenotazione());
            ps.setString(2, p.getStatoPrenotazione());
            ps.setInt(3, p.getIdCliente());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                p.setIdCliente(id);
            }



            st1.executeUpdate(query);
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void eliminaPrenotazione(int id) {
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "DELETE FROM prenotazione WHERE id_prenotazione = " + id;
            st1.executeUpdate(query);
        }    catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

}
