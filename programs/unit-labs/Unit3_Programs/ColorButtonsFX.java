import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ColorButtonsFX extends Application {
    @Override
    public void start(Stage stage) {
        Button red   = new Button("RED");
        Button green = new Button("GREEN");
        red.setOnAction(e -> {
            green.setStyle("-fx-background-color: red;");
            System.out.println("RED button clicked");
        });
        green.setOnAction(e -> {
            red.setStyle("-fx-background-color: green;");
            System.out.println("GREEN button clicked");
        });
        HBox root = new HBox(15, red, green);   // spacing 15
        root.setStyle("-fx-padding: 20;");
        stage.setScene(new Scene(root, 260, 90));
        stage.setTitle("RED / GREEN");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
