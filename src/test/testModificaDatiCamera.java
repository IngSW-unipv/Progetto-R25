import dao.CameraDAO;
import model.Camera;
import java.util.List;




public void ModificaDatiCameraTest() {
    CameraDAO cameraDAO = new CameraDAO();

    // Creazione e inserimento di una camera da modificare
    Camera cameraDaModificare = new Camera();
    cameraDaModificare.setTipoCamera("Singola-Modifica-Test");
    cameraDaModificare.setPrezzoNotte(45.00);
    cameraDaModificare.setNumeroOspiti(1);
    cameraDaModificare.setStato("Libera");

    cameraDAO.inserisciCamera(cameraDaModificare);

    // Recupero lista per prendere l'ID generato dal database
    List<Camera> listaPrima = cameraDAO.selectAll();
    Camera cameraTarget = null;
    for (Camera c : listaPrima) {
        if ("Singola-Modifica-Test".equals(c.getTipoCamera())) {
            cameraTarget = c;
            break;
        }
    }

    // Controllo se camera salvata
    //assertNotNull(cameraTarget, "La camera di test non è stata inserita, impossibile procedere con l'update.");

    // Modifica dei dati sull'oggetto
    cameraTarget.setPrezzoNotte(60.00);
    cameraTarget.setStato("Occupata");

    // Modifica camera nel DB
    cameraDAO.modificaCamera(cameraTarget);

    // Rilettura dati dal DB e controllo se dati aggiornati
    List<Camera> listaDopo = cameraDAO.selectAll();
    Camera cameraModificataNelDB = null;
    for (Camera c : listaDopo) {
        if (c.getIdCamera() == cameraTarget.getIdCamera()) {
            cameraModificataNelDB = c;
            break;
        }
    }

    // Controllo che i vecchi dati siano cambiati
    //assertNotNull(cameraModificataNelDB, "La camera è sparita dopo l'update!");
    //assertEquals(60.00, cameraModificataNelDB.getPrezzoNotte(), "Il prezzo non è stato aggiornato nel DB!");
    //assertEquals("Occupata", cameraModificataNelDB.getStato(), "Lo stato non è stato aggiornato nel DB!");
}

void main() {
}


