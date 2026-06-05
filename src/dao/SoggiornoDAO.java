package dao;

import db.DBConnection;
import model.Cliente;
import model.Prenotazione;
import model.Soggiorno;

import java.sql.*;
import java.util.ArrayList;

public class SoggiornoDAO {

    private String schema;
    private Connection conn;

    public SoggiornoDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Soggiorno> selectAll() {
        ArrayList<Soggiorno> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "SELECT * from soggiorno";
            rs1 = st1.executeQuery(query);

            while(rs1.next()) {
                Soggiorno s = new Soggiorno (rs1.getDate(2), rs1.getDate(3), rs1.getDouble(4));
                result.add(s);
            }
        } catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
        return result;
    }

    public void inserisciSoggiorno (Soggiorno s) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO soggiorno (data_checkin, data_checkout, importo_totale) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setDate(1, (Date) s.getDataCheckIn());
            ps.setDate(2, (Date) s.getDataCheckOut());
            ps.setDouble(3, s.getImportoTotale());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                s.setIdSoggiorno(id);
            }
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void eliminaSoggiorno (int id) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "DELETE FROM soggiorno WHERE id_soggiorno = " + id;
            st1.executeUpdate(query);
        }    catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }




}
