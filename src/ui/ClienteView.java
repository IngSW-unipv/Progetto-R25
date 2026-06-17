package ui;

import dao.ClienteDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Cliente;

import java.util.List;

public class ClienteView {

    private StackPane root;

    public ClienteView(Button editBtn, Button addBtn) {

        root = new StackPane();
        root.setPadding(new Insets(15));


        VBox container = new VBox();
        container.setPadding(new Insets(0,5,0,5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);

        TableView<Cliente> table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);

        PopUpCliente popUpForm = new PopUpCliente();

        container.getChildren().add(table);

        TableColumn<Cliente, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Cliente, String> nomeCol = new TableColumn<>("Nome");
        TableColumn<Cliente, String> cognomeCol = new TableColumn<>("Cognome");
        TableColumn<Cliente, String> codiceFiscaleCol = new TableColumn<>("Codice Fiscale");
        TableColumn<Cliente, String> emailCol = new TableColumn<>("Email");
        TableColumn<Cliente, String> telefonoCol = new TableColumn<>("Telefono");
        TableColumn<Cliente, String> indirizzoCol = new TableColumn<>("Indirizzo");


        idCol.setCellValueFactory(new PropertyValueFactory<>("idCliente"));
        nomeCol.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cognomeCol.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        codiceFiscaleCol.setCellValueFactory(new PropertyValueFactory<>("codiceFiscale"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        telefonoCol.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        indirizzoCol.setCellValueFactory(new PropertyValueFactory<>("indirizzo"));

        table.getColumns().addAll(idCol, nomeCol, cognomeCol, codiceFiscaleCol, emailCol, telefonoCol,indirizzoCol);

        // CSS
        table.setStyle("-fx-border-color: #E2E8F0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-insets: 0; -fx-background-color: #F8FAFC");

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        root.getChildren().addAll(container,popUpForm);

        ClienteDAO dao = new ClienteDAO();
        List<Cliente> lista = dao.selectAll();

        ObservableList<Cliente> dati = FXCollections.observableArrayList(lista);

        table.setItems(dati);

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {

                    boolean selected = newSelection != null;

                    editBtn.setDisable(!selected);
                }
        );

        editBtn.setOnAction(e -> {
            Cliente selezionato = table.getSelectionModel().getSelectedItem();
            if (selezionato != null) {
                popUpForm.mostraCliente(selezionato);
                popUpForm.getBtnSalva().setOnAction(ev -> {

                    // Questo blocco di codice verrà eseguito SOLO quando il receptionist
                    // premerà fisicamente "Salva" nel pop-up!

                    popUpForm.salvaDati();

                    ClienteDAO clienteDAO = new ClienteDAO();

                    // Recuperiamo il cliente aggiornato con i nuovi testi inseriti nei TextField
                    Cliente clienteModificato = popUpForm.getClienteCorrente();

                    // Inviamo le modifiche al DB
                    clienteDAO.modificaCliente(clienteModificato);

                    // Chiudiamo il pop-up
                    popUpForm.setVisible(false);

                    // Aggiorniamo la tabella (che ora leggerà i dati modificati in memoria!)
                    table.refresh();
                });
            }
        });
    }

    public StackPane getView() {
        return root;
    }



}
