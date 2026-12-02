import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GridPaneFX extends Application {
    @Override
    public void start(Stage stage) {
        GridPane g = new GridPane();
        g.setHgap(10);  g.setVgap(8);                    // gaps between cells
        g.setPadding(new Insets(15));
        g.setGridLinesVisible(true);                     // debug: show the grid
        g.add(new Label("Course Enrolment"), 0, 0, 2, 1); // col 0, row 0, colSpan 2
        g.add(new Label("Roll No:"), 0, 1);              // NOTE: column first!
        g.add(new TextField(), 1, 1);
        g.add(new Label("Course:"), 0, 2);
        g.add(new TextField(), 1, 2);
        Button save = new Button("Save");
        g.add(save, 1, 3);
        GridPane.setHalignment(save, HPos.RIGHT);        // align inside its cell
        stage.setScene(new Scene(g, 300, 170));
        stage.setTitle("GridPane");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
