import dao.CameraDAO;
import dao.ClienteDAO;
import dao.PrenotazioneDAO;
import model.Camera;
import model.Cliente;
import model.Prenotazione;
import java.time.LocalDate;

import java.util.ArrayList;

public class TestPrenotazioneDAO {

    public static void main(String[] args) {

        ClienteDAO dao = new ClienteDAO();
        dao.eliminaCliente(5);

        Cliente c1 = new Cliente("Leonardo", "Molinari", "MLNLRD13R13G388A");


    }
}