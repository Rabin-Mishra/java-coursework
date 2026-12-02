import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Stage -> Scene -> root layout (VBox) -> controls
public class HelloFX extends Application {

    @Override
    public void start(Stage stage) {                       // JavaFX calls start() for us
        Label title = new Label("Welcome to JavaFX");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");
        Button greetButton = new Button("Greet");
        Label result = new Label();

        greetButton.setOnAction(e -> {                     // event handler
            String name = nameField.getText().isBlank() ? "Guest" : nameField.getText();
            result.setText("Namaste, " + name + "!");
        });

        VBox root = new VBox(10, title, nameField, greetButton, result);  // vertical layout
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 320, 220));         // scene graph -> scene -> stage
        stage.setTitle("Hello JavaFX");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);                                      // start the JavaFX runtime
    }
}
