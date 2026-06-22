package ui;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Ospite;

import java.util.List;

public class OspiteView {

    private final StackPane root;
    private final TableView<Ospite> table;
    private final PopUpOspite popUpForm;
    private final Button editBtn;
    private final Button addBtn;

    public OspiteView(Button editBtn, Button addBtn) {

        this.editBtn = editBtn;
        this.addBtn = addBtn;
        root = new StackPane();
        root.setPadding(new Insets(15));

        // Container tabella dati
        VBox container = new VBox();
        container.setPadding(new Insets(0,5,0,5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);

        // Istanziamento tabella dati
        table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);
        table.getStyleClass().add("striped");

        // Istanziamento popup di modifica o aggiunta
        popUpForm = new PopUpOspite();

        container.getChildren().add(table);

        // Istanziamento colonne tabella
        TableColumn<Ospite, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Ospite, String> nomeCol = new TableColumn<>("Nome");
        TableColumn<Ospite, String> cognomeCol = new TableColumn<>("Cognome");
        TableColumn<Ospite, String> dataNascitaCol = new TableColumn<>("Data di nascita");
        TableColumn<Ospite, String> emailCol = new TableColumn<>("Email");
        TableColumn<Ospite, String> telefonoCol = new TableColumn<>("Telefono");
        TableColumn<Ospite, String> indirizzoCol = new TableColumn<>("Indirizzo");

        // Dati contenuti nelle colonne tabella
        idCol.setCellValueFactory(new PropertyValueFactory<>("idOspite"));
        nomeCol.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cognomeCol.setCellValueFactory(new PropertyValueFactory<>("cognome"));
        dataNascitaCol.setCellValueFactory(new PropertyValueFactory<>("dataNascita"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        telefonoCol.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        indirizzoCol.setCellValueFactory(new PropertyValueFactory<>("indirizzo"));

        // Aggiunta colonne alla tabella
        table.getColumns().addAll(idCol, nomeCol, cognomeCol, dataNascitaCol, emailCol, telefonoCol,indirizzoCol);

        // Grafica tabella
        table.setStyle("-fx-border-color: #E2E8F0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-insets: 0; -fx-background-color: #F8FAFC");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);

        root.getChildren().addAll(container,popUpForm);

    }

    // SET per riempire tabella con ospiti
    public void setTabellaDati(List<Ospite> listaOspiti) {
        table.setItems(FXCollections.observableArrayList(listaOspiti));
    }

    // GETTER per controller
    public StackPane getView() { return root; }
    public TableView<Ospite> getTable() { return table; }
    public PopUpOspite getPopUpForm() { return popUpForm; }
    public Button getEditBtn() { return editBtn; }
    public Button getAddBtn() { return addBtn; }

}
