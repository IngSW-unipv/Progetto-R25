import dao.ClienteDAO;
import model.Cliente;

import java.util.ArrayList;

public class TestClienteDAO {

    public static void main(String[] args) {

        //cliente c1 = new cliente("Ilaria","Strada","STRLRI72A63L872L");

        ClienteDAO dao = new ClienteDAO();

        dao.eliminaCliente(3);

        ArrayList<Cliente> clienti = dao.selectAll();

        for (Cliente c : clienti) {
            System.out.println(
                    c.getNome() + " - " + c.getCognome() + " - " + c.getCodiceFiscale()
            );
        }
    }









}
