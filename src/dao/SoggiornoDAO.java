package dao;

import db.DBConnection;
import model.Soggiorno;
import java.sql.*;
import java.util.ArrayList;

public class SoggiornoDAO {

    private final String schema;
    private Connection conn;

    public SoggiornoDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Soggiorno> selectAll() {
        ArrayList<Soggiorno> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            // JOIN magica: colleghiamo soggiorno a ospite per prendere nome e cognome
            String query = "SELECT s.*, o.nome, o.cognome FROM soggiorno s " +
                    "JOIN ospite o ON s.fk_Titolare = o.id_ospite";
            rs1 = st1.executeQuery(query);

            while (rs1.next()) {
                // Uniamo nome e cognome letti dal DB in un'unica stringa
                String nomeCompletoTitolare = rs1.getString("nome") + " " + rs1.getString("cognome");

                // Creiamo l'oggetto Soggiorno mappando i campi con i NOMI delle colonne
                Soggiorno s = new Soggiorno(
                        rs1.getInt("id_soggiorno"),
                        rs1.getDate("data_prenotazione").toLocalDate(),
                        rs1.getDate("data_checkin").toLocalDate(),
                        rs1.getDate("data_checkout").toLocalDate(),
                        rs1.getInt("fk_camera"),
                        nomeCompletoTitolare, // Assegnato alla String titolarePrenotazione del tuo Model
                        rs1.getString("stato"),
                        rs1.getDouble("importo_totale")
                );
                result.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
        return result;
    }

    public void modificaSoggiorno(Soggiorno soggiorno) {
        // La WHERE deve puntare a id_soggiorno!
        String sql = "UPDATE soggiorno SET data_checkin = ?, data_checkout = ?, importo_totale = ?, stato = ?, fk_camera = ? WHERE id_soggiorno = ?";
        conn = DBConnection.startConnection(conn, schema);

        if (conn == null) {
            System.out.println("Connessione fallita!");
            return;
        }

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Conversione corretta delle date da LocalDate a java.sql.Date
            pstmt.setDate(1, java.sql.Date.valueOf(soggiorno.getDataCheckIn()));
            pstmt.setDate(2, java.sql.Date.valueOf(soggiorno.getDataCheckOut()));
            pstmt.setDouble(3, soggiorno.getImportoTotale());
            pstmt.setString(4, soggiorno.getStato());
            pstmt.setInt(5, soggiorno.getNumCamera());

            // Clausola WHERE
            pstmt.setInt(6, soggiorno.getIdSoggiorno());

            int righeCoinvolte = pstmt.executeUpdate();
            if (righeCoinvolte > 0) {
                System.out.println("Soggiorno modificato con successo nel DB!");
            }
        } catch (SQLException e) {
            System.err.println("Errore durante la modifica del soggiorno: " + e.getMessage());
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
    }

    public void eliminaSoggiorno(int id) {
        conn = DBConnection.startConnection(conn, schema);
        String query = "DELETE FROM soggiorno WHERE id_soggiorno = ?"; // Molto più sicuro con PreparedStatement

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Soggiorno eliminato con successo!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
    }
}
