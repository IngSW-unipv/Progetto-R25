package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import model.Camera;

public class PopUpCamera extends StackPane {

    private Camera cameraCorrente;
    private final TextField txtNumeroCamera;
    private final TextField txtTipo;
    private final TextField txtPrezzo;
    private final TextField txtNumOspiti;
    private final TextField txtStato;
    private final Button btnSalva;
    private final Button btnChiudiX;

    public PopUpCamera() {

        // SFONDO OSCURATO
        this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.4);");
        this.setVisible(false);

        // ESTETICA E STRUTTURA POP-UP
        BorderPane dialogCorpo = new BorderPane();
        dialogCorpo.setMaxSize(500, 600);
        dialogCorpo.setStyle(
                "-fx-background-color: #FFFFFF; " +
                        "-fx-background-radius: 16; " +
                        "-fx-border-radius: 16; " +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 20, 0, 0, 10);"
        );

        // HEADER POPUP
        AnchorPane header = new AnchorPane();
        header.setPadding(new Insets(24, 24, 16, 24));
        header.setStyle("-fx-border-color: #E2E8F0; -fx-border-width: 0 0 1 0;"); // Linea sotto l'header

        VBox testiHeader = new VBox(4);
        Label titolo = new Label("Scheda Camera");
        titolo.setStyle("-fx-font-size: 20px; -fx-font-weight: 800; -fx-text-fill: #0F172A;");
        Label sottotitolo = new Label("Inserisci o modifica i dati della camera");
        sottotitolo.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748B;");
        testiHeader.getChildren().addAll(titolo, sottotitolo);

        // BOTTONE "X" PER CHIUDERE FINESTRA
        btnChiudiX = new Button("✕");
        btnChiudiX.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: #94A3B8; " +
                        "-fx-font-size: 18px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-cursor: hand; " +
                        "-fx-padding: 0;"
        );

        // Effetto hover sulla X
        btnChiudiX.setOnMouseEntered(_ -> btnChiudiX.setStyle(btnChiudiX.getStyle() + "-fx-text-fill: #EF4444;"));
        btnChiudiX.setOnMouseExited(_ -> btnChiudiX.setStyle(btnChiudiX.getStyle() + "-fx-text-fill: #94A3B8;"));

        // Posizioniamo gli elementi nell'AnchorPane per mettere la X a destra
        AnchorPane.setLeftAnchor(testiHeader, 0.0);
        AnchorPane.setTopAnchor(testiHeader, 0.0);
        AnchorPane.setRightAnchor(btnChiudiX, 0.0);
        AnchorPane.setTopAnchor(btnChiudiX, 0.0);
        header.getChildren().addAll(testiHeader, btnChiudiX);

        dialogCorpo.setTop(header);

        // CORPO CENTRALE SCORREVOLE POPUP
        VBox formContainer = new VBox(18);
        formContainer.setPadding(new Insets(24));
        formContainer.setStyle("-fx-background-color: #FFFFFF;");

        // CAMPI DI TESTO
        txtNumeroCamera = creaCampoForm("Numero camera");
        txtTipo = creaCampoForm("Tipo camera");
        txtPrezzo = creaCampoForm("Prezzo per notte");
        txtNumOspiti = creaCampoForm("Numero ospiti");
        txtStato = creaCampoForm("Stato camera");

        formContainer.getChildren().addAll(
                creaBloccoInput("Numero Camera", txtNumeroCamera),
                creaBloccoInput("Tipo", txtTipo),
                creaBloccoInput("Prezzo per notte", txtPrezzo),
                creaBloccoInput("Numero ospiti", txtNumOspiti),
                creaBloccoInput("Stato camera", txtStato)
        );

        // SCROLLPANE PER SCORRERE VERSO IL BASSO
        ScrollPane scrollPane = new ScrollPane(formContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background-insets: 0; -fx-padding: 0;");
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        dialogCorpo.setCenter(scrollPane);

        // FOOTER CON BOTTONE SALVA
        HBox footer = new HBox();
        footer.setPadding(new Insets(16, 24, 16, 24));
        footer.setAlignment(Pos.CENTER_RIGHT);
        footer.setStyle("-fx-border-color: #E2E8F0; -fx-border-width: 1 0 0 0; -fx-background-color: #F8FAFC; -fx-background-radius: 0 0 16 16; -fx-border-radius: 0 0 16 16;");

        // BOTTONE SALVA
        btnSalva = new Button("Salva Informazioni");
        btnSalva.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 10 20; -fx-cursor: hand;");

        footer.getChildren().add(btnSalva);
        dialogCorpo.setBottom(footer);

        // AGGIUNTA SCROLLPANE A FINESTRA POPUP
        this.getChildren().add(dialogCorpo);
        StackPane.setAlignment(dialogCorpo, Pos.CENTER);

        // CHIUSRA POPUP CON X
        btnChiudiX.setOnAction(_ -> this.setVisible(false));
    }

    // METODO PER CREAZIONE CAMPO DI TESTO
    private TextField creaCampoForm(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
        tf.focusedProperty().addListener((_, _, newVal) -> {
            if (newVal) tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #2563EB; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
            else tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
        });
        return tf;
    }

    // METODO PER CREAZIONE TITOLO E CAMPO DI TESTO
    private VBox creaBloccoInput(String labelText, TextField tf) {
        VBox blocco = new VBox(6);
        Label lbl = new Label(labelText);
        lbl.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #475569;");
        blocco.getChildren().addAll(lbl, tf);
        return blocco;
    }

    // METODO PER MOSTRARE POPUP CON DATI DEL DB
    public void mostraCamera(Camera camera) {
        this.cameraCorrente = camera;
        txtNumeroCamera.setText(String.valueOf(camera.getIdCamera()));
        txtTipo.setText(camera.getTipoCamera());
        txtPrezzo.setText(String.valueOf(camera.getPrezzoNotte()));
        txtNumOspiti.setText(String.valueOf(camera.getNumeroOspiti()));
        txtStato.setText(camera.getStato() != null ? camera.getStato() : "");
        this.setVisible(true);
    }

    public void reset (){
        this.cameraCorrente = new Camera();
        txtNumeroCamera.clear();
        txtTipo.clear();
        txtPrezzo.clear();
        txtNumOspiti.clear();
        txtStato.clear();
    }

    // SALVATAGGIO DATI INSERITI DALL'UTENTE
    public void salvaDati() {
        cameraCorrente.setIdCamera(Integer.parseInt(txtNumeroCamera.getText()));
        cameraCorrente.setTipoCamera(txtTipo.getText());
        cameraCorrente.setPrezzoNotte(Double.parseDouble(txtPrezzo.getText()));
        cameraCorrente.setNumeroOspiti(Integer.parseInt(txtNumOspiti.getText()));
        cameraCorrente.setStato(txtStato.getText());
    }

    public Button getBtnSalva() {
        return this.btnSalva; // Ritorna il reference del bottone interno al pop-up
    }
    public Camera getCameraCorrente() {
        return cameraCorrente;
    }
}