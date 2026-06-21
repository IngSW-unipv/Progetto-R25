package dao;

import db.DBConnection;
import model.Ospite;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class OspiteDAO {

    private final String schema;
    private Connection conn;

    public OspiteDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Ospite> selectAll () {
        ArrayList<Ospite> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn,schema);

        if (conn == null) {
            System.out.println("Connessione fallita!");
            return result;
        }

        try {
            Statement st1 = conn.createStatement();
            String query = "SELECT * from ospite";
            ResultSet rs1 = st1.executeQuery(query);

            while(rs1.next()) {
                Ospite o = new Ospite(rs1.getInt(1), rs1.getString(2), rs1.getString(3), rs1.getString(4),
                                        rs1.getString(5), rs1.getDate(6).toLocalDate(), rs1.getString(7), rs1.getString(8),
                                            rs1.getString(9), rs1.getString(10), rs1.getString(11), rs1.getString(12));
                result.add(o);
            }
        } catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
        return result;
    }

    public void trovaOinserisciOspite (Ospite ospite) {
        conn = DBConnection.startConnection(conn, schema);

        try {
            String query = "INSERT INTO ospite (nome, cognome, genere, codice_fiscale, data_nascita, indirizzo, tipo_documento, numero_documento, stato, telefono, email) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement pstmt = conn.prepareStatement(query)) {
                // 2. Passi i parametri in ordine. Pensa a tutto Java (apici, date, ecc.)!
                pstmt.setString(1, ospite.getNome());
                pstmt.setString(2, ospite.getCognome());
                pstmt.setString(3, ospite.getGenere());
                pstmt.setString(4, ospite.getCodiceFiscale());

                if (ospite.getDataNascita() != null) {
                    pstmt.setDate(5, java.sql.Date.valueOf(ospite.getDataNascita()));
                } else {
                    pstmt.setNull(5, java.sql.Types.DATE);
                }

                pstmt.setString(6, ospite.getIndirizzo());
                pstmt.setString(7, ospite.getTipoDocumento());
                pstmt.setString(8, ospite.getNumeroDocumento());
                pstmt.setString(9, ospite.getStato());
                pstmt.setString(10, ospite.getTelefono());
                pstmt.setString(11, ospite.getEmail());

                // 3. Esegui
                pstmt.executeUpdate();
            }
        } catch (Exception e) {}

        DBConnection.closeConnection(conn);
    }

    public void modificaOspite (Ospite ospite)  {
        String sql = "UPDATE ospite SET nome = ?, cognome = ?, genere = ?, codice_fiscale = ?, data_nascita = ?, indirizzo = ?, tipo_documento = ?," +
                        "numero_documento = ?, stato = ?, telefono = ?, email = ? WHERE id_ospite = ?;";
        conn = DBConnection.startConnection(conn,schema);
        PreparedStatement pstmt;

        if (conn == null) {
            System.out.println("Connessione fallita!");
        }

        // Ipotizzando che tu abbia una classe per gestire la connessione (es. DatabaseConnection)
        try {

            assert conn != null;
            pstmt = conn.prepareStatement(sql);

            // Impostiamo i parametri nell'ordine esatto in cui compaiono nella query SQL
            pstmt.setString(1, ospite.getNome());
            pstmt.setString(2, ospite.getCognome());
            pstmt.setString(3, ospite.getGenere());
            pstmt.setString(4, ospite.getCodiceFiscale());

            if (ospite.getDataNascita() != null) {
                pstmt.setDate(5, java.sql.Date.valueOf(ospite.getDataNascita()));
            } else {
                pstmt.setNull(5, java.sql.Types.DATE);
            }
            pstmt.setString(6, ospite.getIndirizzo());
            pstmt.setString(7, ospite.getTipoDocumento());
            pstmt.setString(8, ospite.getNumeroDocumento());
            pstmt.setString(9, ospite.getStato());
            pstmt.setString(10, ospite.getTelefono());
            pstmt.setString(11, ospite.getEmail());

            // L'ultimo parametro è l'ID usato nella clausola WHERE
            pstmt.setInt(12, ospite.getIdOspite());

            // Eseguiamo l'aggiornamento nel database
            int righeCoinvolte = pstmt.executeUpdate();

            if (righeCoinvolte > 0) {
                System.out.println("Ospite modificato con successo nel DB!");

            }

        } catch (SQLException e) {
            System.err.println("Errore durante la modifica dell'ospite: " + e.getMessage());
            e.printStackTrace();
        }
        DBConnection.closeConnection(conn);
    }


    public int trovaOInserisciOspite(String nome, String cognome, LocalDate dataNascita) {
        // Apriamo la connessione usando la tua classe di utilità
        conn = DBConnection.startConnection(conn, schema);

        PreparedStatement psSelect = null;
        PreparedStatement psInsert = null;
        ResultSet rs = null;

        String querySelect = "SELECT id_ospite FROM ospite WHERE nome = ? AND cognome = ? AND data_nascita = ?";
        String queryInsert = "INSERT INTO ospite (nome, cognome, data_nascita) VALUES (?, ?, ?)";

        try {
            // 1. FASE DI RICERCA (SELECT)
            // Usiamo il PreparedStatement per mappare in modo sicuro le stringhe e la data
            psSelect = conn.prepareStatement(querySelect);
            psSelect.setString(1, nome);
            psSelect.setString(2, cognome);
            psSelect.setDate(3, Date.valueOf(dataNascita)); // Converte LocalDate in java.sql.Date

            rs = psSelect.executeQuery();

            if (rs.next()) {
                // L'ospite esiste già! Recuperiamo il suo ID e lo restituiamo subito
                int idEsistente = rs.getInt("id_ospite");
                return idEsistente;
            }

            // Chiudiamo il ResultSet della select prima di procedere con l'insert
            rs.close();

            // 2. FASE DI INSERIMENTO (INSERT) - se non è stato trovato prima
            // Statement.RETURN_GENERATED_KEYS serve per dire al database che vogliamo indietro l'ID appena creato
            psInsert = conn.prepareStatement(queryInsert, java.sql.Statement.RETURN_GENERATED_KEYS);
            psInsert.setString(1, nome);
            psInsert.setString(2, cognome);
            psInsert.setDate(3, java.sql.Date.valueOf(dataNascita));
            psInsert.executeUpdate();

            // Recuperiamo la chiave (ID) generata automaticamente dal DB
            rs = psInsert.getGeneratedKeys();
            if (rs.next()) {
                int nuovoId = rs.getInt(1);
                return nuovoId;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Chiudiamo tutte le risorse nel blocco finally per evitare di lasciare connessioni appese
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (psSelect != null) psSelect.close(); } catch (Exception e) {}
            try { if (psInsert != null) psInsert.close(); } catch (Exception e) {}
            DBConnection.closeConnection(conn);
        }

        return 0; // Restituisce 0 solo se qualcosa è andato storto (es. errore di connessione)
    }


}

