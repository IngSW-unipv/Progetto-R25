package test;

import dao.CameraDAO;
import model.Camera;
import java.util.List;

public class CameraDAOTest {


    public void testInserimentoEDownloadCamera() {
        CameraDAO cameraDAO = new CameraDAO();

        // Creazione camera di test
        Camera nuovaCamera = new Camera();
        nuovaCamera.setTipoCamera("Doppia Test");
        nuovaCamera.setPrezzoNotte(99.00);
        nuovaCamera.setNumeroOspiti(2);
        nuovaCamera.setStato("Libera");

        // Inserimento nel DB tramite il DAO
        cameraDAO.inserisciCamera(nuovaCamera);

        // Recupero lista camere aggiornata dal DB
        List<Camera> listaCamere = cameraDAO.selectAll();

        // Verifica che nella lista ci sia la camera inserita
        boolean trovata = false;
        for (Camera c : listaCamere) {
            if ("Doppia Test JUnit".equals(c.getTipoCamera()) && c.getPrezzoNotte() == 99.00) {
                trovata = true;
                break;
            }
        }

        //assertTrue(trovata, "La camera inserita tramite DAO non è stata trovata nel Database!");
    }
}
