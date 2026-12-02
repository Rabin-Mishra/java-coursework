import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloFX extends Application {
    @Override
    public void start(Stage stage) {             // UI entry point
        Label msg = new Label("Hello, JavaFX!");   // a node
        StackPane root = new StackPane(msg);       // root node
        Scene scene = new Scene(root, 300, 150);   // the scene
        stage.setTitle("First JavaFX App");        // stage = window
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);                // starts the JavaFX runtime
    }
}
