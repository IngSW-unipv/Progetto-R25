import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnessione {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_manager?useSSL=false&serverTimezone=UTC",
                    "root",
                    "root"
            );
            System.out.println("Connessione OK");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
