package ui;

import javafx.beans.property.SimpleStringProperty;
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
import model.Camera;
import model.Ospite;
import model.Soggiorno;

import java.util.List;

public class SoggiornoView {

    private final StackPane root;
    private final TableView<Soggiorno> table;
    private final PopUpSoggiorno popUpForm;
    private final Button editBtn;
    private final Button addBtn;

    public SoggiornoView(Button editBtn, Button addBtn) {

        this.editBtn = editBtn;
        this.addBtn = addBtn;
        root = new StackPane();
        root.setPadding(new Insets(15));

        // Container tabella dati soggiorno
        VBox container = new VBox();
        container.setPadding(new Insets(0,5,0,5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);

        // Istanziamento tabella
        table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);

        // Istanziamento popup di modifica/aggiunta
        popUpForm = new PopUpSoggiorno();

        container.getChildren().add(table);

        // Istanziamento colonne tabella
        TableColumn<Soggiorno, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Soggiorno, String> dataPrenotazioneCol = new TableColumn<>("Data Prenotazione");
        TableColumn<Soggiorno, String> dataCheckInCol = new TableColumn<>("Data Check-in");
        TableColumn<Soggiorno, String> dataCheckOutCol = new TableColumn<>("Data Check-Out");
        TableColumn<Soggiorno, String> cameraCol = new TableColumn<>("Camera");
        TableColumn<Soggiorno, String> titolareCol = new TableColumn<>("Intestatario");
        TableColumn<Soggiorno, String> statoCol = new TableColumn<>("Stato");

        // Formato dati colonne tabella
        idCol.setCellValueFactory(new PropertyValueFactory<>("idSoggiorno"));
        dataPrenotazioneCol.setCellValueFactory(new PropertyValueFactory<>("dataPrenotazione"));
        dataCheckInCol.setCellValueFactory(new PropertyValueFactory<>("dataCheckIn"));
        dataCheckOutCol.setCellValueFactory(new PropertyValueFactory<>("dataCheckOut"));
        cameraCol.setCellValueFactory(cellData -> {
            Camera c = cellData.getValue().getcamera();
            return new SimpleStringProperty(c.getIdCamera() + " - " + c.getTipoCamera());
        });
        titolareCol.setCellValueFactory(cellData -> {
            Ospite t = cellData.getValue().getTitolarePrenotazione();
            return new SimpleStringProperty(t.getNome() + " " + t.getCognome());
        });
        statoCol.setCellValueFactory(new PropertyValueFactory<>("stato"));

        // Inserimento colonne nella tabella
        table.getColumns().addAll(idCol, dataPrenotazioneCol, dataCheckInCol, dataCheckOutCol, cameraCol, titolareCol, statoCol);

        // Grafica tabella
        table.setStyle("-fx-border-color: #E2E8F0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-insets: 0; -fx-background-color: #F8FAFC");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        table.getStyleClass().add("striped");

        root.getChildren().addAll(container, popUpForm);

    }

    // Metodo per inserimento dati nella tabella
    public void setTabellaDati(List<Soggiorno> listaSoggiorni) {
        table.setItems(FXCollections.observableArrayList(listaSoggiorni));
    }

    // GETTER dei nodi grafici e dei bottoni passati
    public StackPane getView() { return root; }
    public TableView<Soggiorno> getTable() { return table; }
    public PopUpSoggiorno getPopUpForm() { return popUpForm; }
    public Button getEditBtn() { return editBtn; }
    public Button getAddBtn() { return addBtn; }

}