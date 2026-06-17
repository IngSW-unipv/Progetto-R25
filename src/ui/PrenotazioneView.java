package ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.Cliente;
import model.Prenotazione;

public class PrenotazioneView {
    private StackPane root;

    public PrenotazioneView(Button editBtn, Button addBtn) {

        root = new StackPane();
        root.setPadding(new Insets(15));


        VBox container = new VBox();
        container.setPadding(new Insets(0, 5, 0, 5));
        container.setAlignment(Pos.CENTER);
        VBox.setVgrow(container, Priority.ALWAYS);

        TableView<Prenotazione> table = new TableView<>();
        VBox.setVgrow(table, Priority.ALWAYS);
        container.getChildren().add(table);



        root.getChildren().addAll(container);
    }

    public StackPane getView() {
        return root;
    }
}
