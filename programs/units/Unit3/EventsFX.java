import javafx.application.Application;
import javafx.event.*;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventsFX extends Application {
    @Override
    public void start(Stage stage) {
        Label status = new Label("status");
        Button btn = new Button("Click me");

        // 1. Lambda (preferred)
        btn.setOnAction(e -> status.setText("Clicked (lambda)"));
        // 2. Anonymous class - EventHandler<ActionEvent> has ONE method: handle()
        btn.addEventHandler(ActionEvent.ACTION, new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                System.out.println("handle() called by " + ((Button) e.getSource()).getText());
            }
        });

        // 3. Properties & binding: mirror updates automatically as you type
        TextField field = new TextField();
        Label mirror = new Label();
        mirror.textProperty().bind(field.textProperty());
        Label length = new Label();
        length.textProperty().bind(field.textProperty().length().asString("length = %d"));

        VBox root = new VBox(8, btn, status, field, mirror, length);
        root.setPadding(new Insets(12));
        root.setOnMouseClicked(e -> System.out.println("mouse at " + e.getX() + ", " + e.getY()));
        Scene scene = new Scene(root, 260, 200);
        scene.setOnKeyPressed(e -> System.out.println("key " + e.getCode()));
        stage.setScene(scene);
        stage.setTitle("JavaFX Events & Binding");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
