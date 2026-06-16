package ui;

import dao.OspiteDAO;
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
import model.Ospite;

import java.util.List;

public class OspiteView {

    private VBox root;

    public OspiteView(Button editBtn, Button deleteBtn) {

        root = new VBox(10);
        root.setPadding(new Insets(15));


        VBox container = new VBox();
        container.setPadding(new Insets(0,5,0,5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);




        TableView<Ospite> table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);


        container.getChildren().add(table);

        TableColumn<Ospite, Integer> idCol = new TableColumn<>("ID");
        TableColumn<Ospite, String> nomeCol = new TableColumn<>("Nome");
        TableColumn<Ospite, String> cognomeCol = new TableColumn<>("Cognome");


        idCol.setCellValueFactory(new PropertyValueFactory<>("idOspite"));
        nomeCol.setCellValueFactory(new PropertyValueFactory<>("nome"));
        cognomeCol.setCellValueFactory(new PropertyValueFactory<>("cognome"));

        table.getColumns().addAll(idCol, nomeCol, cognomeCol);

        // CSS
        table.setStyle("-fx-border-color: #E2E8F0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-background-insets: 0; -fx-background-color: #F8FAFC");

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        root.getChildren().addAll(container);

        OspiteDAO dao = new OspiteDAO();
        List<Ospite> lista = dao.selectAll();

        ObservableList<Ospite> dati =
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
