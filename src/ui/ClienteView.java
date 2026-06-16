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
import javafx.scene.layout.VBox;
import model.Cliente;

import java.util.List;

public class ClienteView {

    private VBox root;

    public ClienteView(Button editBtn, Button deleteBtn) {

        root = new VBox(10);
        root.setPadding(new Insets(15));


        VBox container = new VBox();
        container.setPadding(new Insets(0,5,0,5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);




        TableView<Cliente> table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);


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
        root.getChildren().addAll(container);

        ClienteDAO dao = new ClienteDAO();
        List<Cliente> lista = dao.selectAll();

        ObservableList<Cliente> dati =
                FXCollections.observableArrayList(lista);

        table.setItems(dati);


        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {

                    boolean selected = newSelection != null;

                    editBtn.setDisable(!selected);
                    deleteBtn.setDisable(!selected);
                }
        );





    }

    public VBox getView() {
        return root;
    }



}
