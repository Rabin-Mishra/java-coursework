import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BorderPaneFX extends Application {
    @Override
    public void start(Stage stage) {
        HBox top = new HBox(10, new Button("Home"),
                new Button("Courses"), new Button("Contact"));
        VBox left = new VBox(10, new Button("Unit 1"),
                new Button("Unit 2"), new Button("Unit 3"));
        top.setPadding(new Insets(10));
        left.setPadding(new Insets(10));

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setLeft(left);
        root.setCenter(new Label("Content area"));
        root.setBottom(new Label("  (c) Cosmos College"));

        stage.setScene(new Scene(root, 420, 260));
        stage.setTitle("BorderPane + HBox + VBox");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
