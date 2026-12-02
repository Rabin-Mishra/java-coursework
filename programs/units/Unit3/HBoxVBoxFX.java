import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HBoxVBoxFX extends Application {
    @Override
    public void start(Stage stage) {
        HBox row = new HBox(10);                         // spacing 10 between children
        row.getChildren().addAll(new Button("Prev"), new Button("Play"), new Button("Next"));
        row.setAlignment(Pos.CENTER);                    // centre the children

        VBox col = new VBox(8);                          // one column
        col.getChildren().addAll(new Label("Name"), new TextField(), new Label("Email"), new TextField(), row);
        col.setPadding(new Insets(15));                  // space inside the border
        col.setStyle("-fx-border-color: #888; -fx-border-style: dashed;");

        stage.setScene(new Scene(col, 280, 210));
        stage.setTitle("HBox inside VBox");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
