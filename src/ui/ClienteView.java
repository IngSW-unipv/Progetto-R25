package ui;

import dao.ClienteDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Cliente;

import java.util.List;

public class ClienteView {

    private VBox root;

    public ClienteView(Button editBtn, Button deleteBtn) {

        root = new VBox(10);
        root.setPadding(new Insets(15));


        StackPane tableContainer = new StackPane();
        tableContainer.setPadding(new Insets(10));
        tableContainer.getStyleClass().add("card");
        tableContainer.setStyle(
                "-fx-background-radius: 12;" +
                        "-fx-border-radius: 12;" +
                        "-fx-border-color: red"
        );



        TableView<Cliente> table = new TableView<>();
        table.setMaxWidth(1000);
        table.getStyleClass().add("striped");
        table.setStyle("-fx-background-color: transparent");

        tableContainer.getChildren().add(table);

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
        root.getChildren().addAll(tableContainer);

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
