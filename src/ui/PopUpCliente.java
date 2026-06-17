package ui;

import dao.ClienteDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import model.Cliente;

    public class PopUpCliente extends StackPane {

        private Cliente clienteCorrente;
        private TextField txtNome, txtCognome, txtCf, txtEmail, txtTelefono, txtIndirizzo;
        private Button btnSalva, btnChiudiX;

        public PopUpCliente() {

            // 1. SFONDO OSCURATO (Copre tutta l'applicazione e blocca i clic sotto)
            this.setStyle("-fx-background-color: rgba(0, 0, 0, 0.4);"); // Nero al 40% di opacità
            this.setVisible(false);

            // 2. IL CORPO DEL POP-UP (Il rettangolo bianco arrotondato)
            BorderPane dialogCorpo = new BorderPane();
            dialogCorpo.setMaxSize(500, 600); // Dimensioni massime del pop-up fisso al centro
            dialogCorpo.setStyle(
                    "-fx-background-color: #FFFFFF; " +
                            "-fx-background-radius: 16; " + // ANGOLI ARROTONDATI
                            "-fx-border-radius: 16; " +
                            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 20, 0, 0, 10);" // Ombra moderna
            );

            // --- HEADER CON TITOLO E LA "X" IN ALTO A DESTRA ---
            AnchorPane header = new AnchorPane();
            header.setPadding(new Insets(24, 24, 16, 24));
            header.setStyle("-fx-border-color: #E2E8F0; -fx-border-width: 0 0 1 0;"); // Linea sotto l'header

            VBox testiHeader = new VBox(4);
            Label titolo = new Label("Scheda Cliente");
            titolo.setStyle("-fx-font-size: 20px; -fx-font-weight: 800; -fx-text-fill: #0F172A;");
            Label sottotitolo = new Label("Inserisci o modifica i dati dell'ospite");
            sottotitolo.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748B;");
            testiHeader.getChildren().addAll(titolo, sottotitolo);

            // Bottone "X" di chiusura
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
            btnChiudiX.setOnMouseEntered(e -> btnChiudiX.setStyle(btnChiudiX.getStyle() + "-fx-text-fill: #EF4444;"));
            btnChiudiX.setOnMouseExited(e -> btnChiudiX.setStyle(btnChiudiX.getStyle() + "-fx-text-fill: #94A3B8;"));

            // Posizioniamo gli elementi nell'AnchorPane per mettere la X a destra
            AnchorPane.setLeftAnchor(testiHeader, 0.0);
            AnchorPane.setTopAnchor(testiHeader, 0.0);
            AnchorPane.setRightAnchor(btnChiudiX, 0.0);
            AnchorPane.setTopAnchor(btnChiudiX, 0.0);
            header.getChildren().addAll(testiHeader, btnChiudiX);

            dialogCorpo.setTop(header);

            // --- CORPO CENTRALE SCORREVOLE (I TEXTFIELD) ---
            VBox formContainer = new VBox(18);
            formContainer.setPadding(new Insets(24));
            formContainer.setStyle("-fx-background-color: #FFFFFF;");

            txtNome = creaCampoForm("Nome");
            txtCognome = creaCampoForm("Cognome");
            txtCf = creaCampoForm("Codice Fiscale");
            txtEmail = creaCampoForm("Email");
            txtTelefono = creaCampoForm("Telefono");
            txtIndirizzo = creaCampoForm("Indirizzo di Residenza");

            formContainer.getChildren().addAll(
                    creaBloccoInput("Nome", txtNome),
                    creaBloccoInput("Cognome", txtCognome),
                    creaBloccoInput("Codice Fiscale", txtCf),
                    creaBloccoInput("Email", txtEmail),
                    creaBloccoInput("Telefono", txtTelefono),
                    creaBloccoInput("Indirizzo", txtIndirizzo)
            );

            // Lo ScrollPane permette di scorrere verso il basso se la finestra è piccola
            ScrollPane scrollPane = new ScrollPane(formContainer);
            scrollPane.setFitToWidth(true);
            scrollPane.setStyle("-fx-background-color: transparent; -fx-background-insets: 0; -fx-padding: 0;");
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

            dialogCorpo.setCenter(scrollPane);

            // --- FOOTER CON IL BOTTONE SALVA ---
            HBox footer = new HBox();
            footer.setPadding(new Insets(16, 24, 16, 24));
            footer.setAlignment(Pos.CENTER_RIGHT);
            footer.setStyle("-fx-border-color: #E2E8F0; -fx-border-width: 1 0 0 0; -fx-background-color: #F8FAFC; -fx-background-radius: 0 0 16 16; -fx-border-radius: 0 0 16 16;");

            btnSalva = new Button("Salva Informazioni");
            btnSalva.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 10 20; -fx-cursor: hand;");

            footer.getChildren().add(btnSalva);
            dialogCorpo.setBottom(footer);

            // Aggiungiamo il corpo al centro di questo StackPane
            this.getChildren().add(dialogCorpo);
            StackPane.setAlignment(dialogCorpo, Pos.CENTER);

            btnChiudiX.setOnAction(e -> {
                this.setVisible(false);
            });
        }

        private TextField creaCampoForm(String prompt) {
            TextField tf = new TextField();
            tf.setPromptText(prompt);
            tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
            tf.focusedProperty().addListener((obs, old, newVal) -> {
                if (newVal) tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #2563EB; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
                else tf.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CBD5E1; -fx-border-radius: 6; -fx-padding: 10; -fx-font-size: 14px;");
            });
            return tf;
        }

        private VBox creaBloccoInput(String labelText, TextField tf) {
            VBox blocco = new VBox(6);
            Label lbl = new Label(labelText);
            lbl.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #475569;");
            blocco.getChildren().addAll(lbl, tf);
            return blocco;
        }

        public void mostraCliente(Cliente cliente) {
            this.clienteCorrente = cliente;
            txtNome.setText(cliente.getNome() != null ? cliente.getNome() : "");
            txtCognome.setText(cliente.getCognome() != null ? cliente.getCognome() : "");
            txtCf.setText(cliente.getCodiceFiscale() != null ? cliente.getCodiceFiscale() : "");
            txtEmail.setText(cliente.getEmail() != null ? cliente.getEmail() : "");
            txtTelefono.setText(cliente.getTelefono() != null ? cliente.getTelefono() : "");
            txtIndirizzo.setText(cliente.getIndirizzo() != null ? cliente.getIndirizzo() : "");

            this.setVisible(true);
        }

        public void salvaDati() {
            clienteCorrente.setNome(txtNome.getText());
            clienteCorrente.setCognome(txtCognome.getText());
            clienteCorrente.setCodiceFiscale(txtCf.getText());
            clienteCorrente.setEmail(txtEmail.getText());
            clienteCorrente.setTelefono(txtTelefono.getText());
            clienteCorrente.setIndirizzo(txtIndirizzo.getText());
        }

        public Button getBtnSalva() {
            return this.btnSalva; // Ritorna il reference del bottone interno al pop-up
        }

        public Cliente getClienteCorrente() {
            return clienteCorrente;
        }
    }

