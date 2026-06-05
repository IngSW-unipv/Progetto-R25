import dao.CameraDAO;
import model.Camera;
import model.Cliente;

import java.util.ArrayList;

public class TestCameraDAO {

    public static void main(String[] args) {

       CameraDAO dao = new CameraDAO();
       Camera c1 = new Camera(103,"doppia",120);

        dao.eliminaCamera(103);

       ArrayList<Camera> camere = dao.selectAll();

        for (Camera c : camere) {
            System.out.println(
                    c.getIdCamera() + " - " + c.getTipoCamera() + " - " + c.getPrezzoNotte()
            );
        }

    }


}
