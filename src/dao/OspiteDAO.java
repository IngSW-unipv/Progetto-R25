package dao;

import db.DBConnection;
import model.Cliente;
import model.Ospite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class OspiteDAO {

    private String schema;
    private Connection conn;

    public OspiteDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Ospite> selectAll () {
        ArrayList<Ospite> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "SELECT * from ospite";
            rs1 = st1.executeQuery(query);

            while(rs1.next()) {
                Ospite o = new Ospite(rs1.getString(2), rs1.getString(3));
                result.add(o);
            }
        } catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
        return result;
    }

    public void inserisciCliente (Ospite o) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO ospite (nome, cognome, codice_fiscale) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, o.getNome());
            ps.setString(2, o.getCognome());
            ps.setString(3, o.getCodiceFiscale());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                o.setIdOspite(id);
            }
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void eliminaOspite (int id) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "DELETE FROM ospite WHERE id_ospite = " + id;
            st1.executeUpdate(query);
        }    catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }



}
