package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection startConnection(Connection conn, String schema) {

        String HOST = "maglev.proxy.rlwy.net";
        String PORT = "53292";
        String USER = "root";
        String PASSWORD = "PrJoMMtKaPxISKrtNsVnllyTtdlgwxTf"; // la tua password

        if ( isOpen(conn) ) closeConnection(conn);

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://" + HOST + ":" + PORT + "/" + schema + "?useSSL=true&allowPublicKeyRetrieval=true&serverTimezone=UTC" ;
            conn = DriverManager.getConnection(url, USER, PASSWORD);
            System.out.println("Connessione riuscita!");
            return conn;

        } catch (Exception e)
        {
            System.out.println("Errore nella connessione!");
            e.printStackTrace();
            return null;
        }
    }

    public static boolean isOpen(Connection conn) {
        if (conn == null)
            return false;
        else
            return true;
    }

    public static Connection closeConnection(Connection conn) {

        if ( !isOpen(conn) ) return null;

        try
        {
            conn.close();
            conn = null;
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            return null;
        }
        return conn;
    }
}
