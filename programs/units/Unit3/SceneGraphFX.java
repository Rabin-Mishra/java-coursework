import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// Builds a small scene graph and prints it as a tree
public class SceneGraphFX extends Application {
    static void print(Node n, String indent) {
        String kind = (n instanceof Parent p && !(n instanceof Control)) ? "Parent" : "leaf";
        String text = n instanceof Labeled l ? " \"" + l.getText() + "\"" : "";
        System.out.println(indent + n.getClass().getSimpleName() + text + "  [" + kind + "]");
        if (n instanceof Pane p) for (Node c : p.getChildren()) print(c, indent + "    ");
    }
    @Override
    public void start(Stage stage) {
        Label title = new Label("Student Search");
        HBox row = new HBox(8, new TextField("Roll no."), new Button("Find"));
        VBox root = new VBox(10, title, row, new Button("Clear"));
        root.setStyle("-fx-padding: 12;");
        print(root, "");                                     // root of the scene graph
        stage.setScene(new Scene(root, 260, 130));           // Scene holds the graph
        stage.setTitle("Scene Graph");                       // Stage = window
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
