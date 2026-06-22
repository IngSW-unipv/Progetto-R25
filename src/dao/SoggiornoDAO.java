package dao;

import db.DBConnection;
import model.Soggiorno;
import java.sql.*;
import java.util.ArrayList;
import model.Ospite;
import model.Camera;

public class SoggiornoDAO {

    private final String schema;
    private Connection conn;

    public SoggiornoDAO() {
        super();
        this.schema = "hotel_manager";
    }

    // METODO PER RESTITUZIONE ELENCO DI TUTTI I SOGGIORNI CON RELATIVI DATI
    public ArrayList<Soggiorno> selectAll() {
        ArrayList<Soggiorno> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn, schema);
        Statement st1 = null;
        ResultSet rs1 = null;

        try {
            st1 = conn.createStatement();

            // Ottenimento di tutti i dati di Soggiorno, Ospite (Titolare) e Camera con una JOIN
            String query = "SELECT s.*, " +
                    "o.id_ospite, o.nome, o.cognome, o.genere, o.codice_fiscale, o.data_nascita, " +
                    "o.indirizzo, o.tipo_documento, o.numero_documento, o.stato AS stato_ospite, o.telefono, o.email, " +
                    "c.id_camera, c.tipo, c.prezzo_notte, c.numero_ospiti, c.stato AS stato_camera " +
                    "FROM soggiorno s " +
                    "JOIN ospite o ON s.fk_titolare = o.id_ospite " +
                    "JOIN camera c ON s.fk_camera = c.id_camera";

            rs1 = st1.executeQuery(query);

            while (rs1.next()) {

                // 1. Inserimento in OSPITE TITOLARE dei sui dati nel DB
                Ospite titolare = new Ospite();
                titolare.setIdOspite(rs1.getInt("id_ospite"));
                titolare.setNome(rs1.getString("nome"));
                titolare.setCognome(rs1.getString("cognome"));
                titolare.setGenere(rs1.getString("genere"));
                titolare.setCodiceFiscale(rs1.getString("codice_fiscale"));
                titolare.setDataNascita(rs1.getDate("data_nascita") != null ? rs1.getDate("data_nascita").toLocalDate() : null);
                titolare.setIndirizzo(rs1.getString("indirizzo"));
                titolare.setTipoDocumento(rs1.getString("tipo_documento"));
                titolare.setNumeroDocumento(rs1.getString("numero_documento"));
                titolare.setStato(rs1.getString("stato_ospite"));
                titolare.setTelefono(rs1.getString("telefono"));
                titolare.setEmail(rs1.getString("email"));

                // Inserimento in CAMERA dei suoi dati presenti nel DB
                Camera camera = new Camera();
                camera.setIdCamera(rs1.getInt("id_camera"));
                camera.setTipoCamera(rs1.getString("tipo"));
                camera.setPrezzoNotte(rs1.getDouble("prezzo_notte"));
                camera.setNumeroOspiti(rs1.getInt("numero_ospiti"));
                camera.setStato(rs1.getString("stato_camera"));

                // Inserimento in SOGGIORNO dei dati presenti nel DB
                Soggiorno s = new Soggiorno();
                s.setIdSoggiorno(rs1.getInt("id_soggiorno"));
                s.setDataPrenotazione(rs1.getDate("data_prenotazione").toLocalDate());
                s.setDataCheckIn(rs1.getDate("data_checkin") != null ? rs1.getDate("data_checkin").toLocalDate() : null);
                s.setDataCheckOut(rs1.getDate("data_checkout") != null ? rs1.getDate("data_checkout").toLocalDate() : null);
                s.setStato(rs1.getString("stato"));
                s.setImportoTotale(rs1.getDouble("importo_totale"));

                // Inserimento in SOGGIORNO dell'ospite titolare e camera
                s.setTitolarePrenotazione(titolare);
                s.setcamera(camera);

                // Caricamento elenco ospiti di quel soggiorno con query join nella tabella di giunzione
                ArrayList<Ospite> ospitiEffettivi = new ArrayList<>();
                String queryGiunzione = "SELECT o.* FROM soggiorno_ospite ps " +
                        "JOIN ospite o ON ps.fk_ospite = o.id_ospite " +
                        "WHERE ps.fk_soggiorno = ?";

                try (PreparedStatement psG = conn.prepareStatement(queryGiunzione)) {
                    psG.setInt(1, s.getIdSoggiorno());
                    try (ResultSet rsG = psG.executeQuery()) {
                        while (rsG.next()) {
                            Ospite ospiteEffettivo = new Ospite();
                            ospiteEffettivo.setIdOspite(rsG.getInt("id_ospite"));
                            ospiteEffettivo.setNome(rsG.getString("nome"));
                            ospiteEffettivo.setCognome(rsG.getString("cognome"));
                            ospitiEffettivi.add(ospiteEffettivo);
                        }
                    }
                }
                // Inserimento elenco ospiti in SOGGIORNO
                s.setOspitiEffettivi(ospitiEffettivi);

                result.add(s);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // CHIUSURA DEI RESULTSET
            try { if (rs1 != null) rs1.close(); } catch (Exception _){}
            try { if (st1 != null) st1.close(); } catch (Exception _){}
        }
        DBConnection.closeConnection(conn);
        return result;
    }

    // METODO PER L'INSERIMENTO DI UN NUOVO SOGGIORNO
    public void aggiungiSoggiorno (Soggiorno soggiorno) {
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO soggiorno (data_prenotazione, data_checkin, data_checkout, importo_totale, stato, fk_titolare, fk_camera) VALUES (" +
                    "'" + soggiorno.getDataPrenotazione() + "', " + "'" + soggiorno.getDataCheckIn() + "', " +
                    "'" + soggiorno.getDataCheckOut() + "', " + soggiorno.getImportoTotale() + ", " + "'" + soggiorno.getStato() + "', " + soggiorno.getTitolarePrenotazione().getIdOspite() +
                    ", " + soggiorno.getcamera().getIdCamera() + ")";

            // Esecuzione query e richiesta restituzione ID generato dal DB
            st1.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            // Recupero ID generato dal DB
            int idSoggiornoNuovo = 0;
            rs1 = st1.getGeneratedKeys();
            if (rs1.next()) {
                idSoggiornoNuovo = rs1.getInt(1);
            }

            // CICLO PER GLI OSPITI: Se abbiamo l'ID e ci sono ospiti nella lista, li salviamo
            if (idSoggiornoNuovo > 0 && soggiorno.getOspitiEffettivi() != null) {
                for (Ospite o : soggiorno.getOspitiEffettivi()) {
                    String queryGiunzione = "INSERT INTO soggiorno_ospite (fk_soggiorno, fk_ospite) VALUES (" +
                            idSoggiornoNuovo + ", " + o.getIdOspite() + ")";
                    st1.executeUpdate(queryGiunzione);
                }
            }

        } catch (Exception e) {e.printStackTrace();}

        DBConnection.closeConnection(conn);
    }

    // METODO PER MODIFICA DI UN SOGGIORNO GIA' PRESENTE
    public void modificaSoggiorno(Soggiorno soggiorno) {
        conn = DBConnection.startConnection(conn, schema);
        Statement st1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO soggiorno (data_prenotazione, data_checkin, data_checkout, importo_totale, stato, fk_titolare, fk_camera) VALUES (" +
                    soggiorno.getDataPrenotazione() + ", " + "'" + soggiorno.getDataCheckIn() + "', " +
                    soggiorno.getDataCheckOut() + ", " + soggiorno.getImportoTotale() + ", " + "'" + soggiorno.getStato() + "', " + soggiorno.getTitolarePrenotazione().getIdOspite() +
                    soggiorno.getcamera().getIdCamera() + ")";
            st1.executeUpdate(query);
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }
}
