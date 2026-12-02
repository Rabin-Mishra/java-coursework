import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Styling with an external CSS file + style classes + an inline style
public class CssFX extends Application {
    @Override
    public void start(Stage stage) {
        Label title = new Label("Cosmos College");
        title.getStyleClass().add("title");               // style class from app.css
        Button ok = new Button("Primary");
        ok.getStyleClass().add("primary");
        Button cancel = new Button("Default");
        Label note = new Label("inline style");
        note.setStyle("-fx-text-fill: #c8102e; -fx-font-style: italic;");   // inline

        VBox root = new VBox(10, title, ok, cancel, note);
        root.setPadding(new Insets(15));
        Scene scene = new Scene(root, 240, 190);
        scene.getStylesheets().add("file:app.css");       // external stylesheet
        stage.setScene(scene);
        stage.setTitle("JavaFX CSS");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
