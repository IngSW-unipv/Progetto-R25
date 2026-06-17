package dao;

import db.DBConnection;
import model.Cliente;

import java.sql.*;
import java.util.ArrayList;

public class ClienteDAO {

    private String schema;
    private Connection conn;

    public ClienteDAO() {
        super();
        this.schema = "hotel_manager";
    }

    public ArrayList<Cliente> selectAll () {
        ArrayList<Cliente> result = new ArrayList<>();
        conn = DBConnection.startConnection(conn,schema);

        if (conn == null) {
            System.out.println("Connessione fallita!");
            return result;
        }

        try {
            Statement st1 = conn.createStatement();
            String query = "SELECT * from cliente";
            ResultSet rs1 = st1.executeQuery(query);

            while(rs1.next()) {
                Cliente c = new Cliente(rs1.getInt(1), rs1.getString(2), rs1.getString(3), rs1.getString(4));
                c.setEmail(rs1.getString(5));
                c.setCodiceFiscale(rs1.getString(6));
                c.setDataNascita(rs1.getDate(7));
                c.setIndirizzo(rs1.getString(8));
                result.add(c);
            }
        } catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
        return result;
    }

    public void inserisciCliente (Cliente c) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query =  "INSERT INTO cliente (nome, cognome, cellula) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.getNome());
            ps.setString(2, c.getCognome());
            ps.setString(3, c.getCodiceFiscale());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                c.setIdCliente(id);
            }
        }   catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void eliminaCliente (int id) {
        conn = DBConnection.startConnection(conn,schema);
        Statement st1;
        ResultSet rs1;

        try {
            st1 = conn.createStatement();
            String query = "DELETE FROM cliente WHERE id_cliente = " + id;
            st1.executeUpdate(query);
        }    catch (Exception e) {e.printStackTrace();}
        DBConnection.closeConnection(conn);
    }

    public void modificaCliente (Cliente cliente)  {
        String sql = "UPDATE cliente SET nome = ?, cognome = ?, codice_fiscale = ?, mail = ?, telefono = ?, indirizzo = ? WHERE id_cliente = ?;";
        conn = DBConnection.startConnection(conn,schema);
        PreparedStatement pstmt;
        ResultSet rs1;

        // Ipotizzando che tu abbia una classe per gestire la connessione (es. DatabaseConnection)
        try {

            pstmt = conn.prepareStatement(sql);

            // Impostiamo i parametri nell'ordine esatto in cui compaiono nella query SQL
            pstmt.setString(1, cliente.getNome());
            pstmt.setString(2, cliente.getCognome());
            pstmt.setString(3, cliente.getCodiceFiscale());
            pstmt.setString(4, cliente.getEmail());
            pstmt.setString(5, cliente.getTelefono());
            pstmt.setString(6, cliente.getIndirizzo());

            // L'ultimo parametro è l'ID usato nella clausola WHERE
            pstmt.setInt(7, cliente.getIdCliente());

            // Eseguiamo l'aggiornamento nel database
            int righeCoinvolte = pstmt.executeUpdate();

            if (righeCoinvolte > 0) {
                System.out.println("Cliente modificato con successo nel DB!");

            }

        } catch (SQLException e) {
            System.err.println("Errore durante la modifica del cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
    }
