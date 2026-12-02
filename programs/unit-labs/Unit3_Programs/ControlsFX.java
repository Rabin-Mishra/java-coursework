import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ControlsFX extends Application {
    @Override
    public void start(Stage stage) {
        TextField name = new TextField();
        name.setPromptText("Full name");    // hint text
        RadioButton m  = new RadioButton("Male");
        RadioButton fm = new RadioButton("Female");
        ToggleGroup g = new ToggleGroup();  // one choice
        m.setToggleGroup(g);  fm.setToggleGroup(g);
        ComboBox<String> prog = new ComboBox<>();
        prog.getItems().addAll("BE Computer", "BE IT",
                               "BE Software");
        CheckBox hostel = new CheckBox("Needs hostel");
        Slider sem = new Slider(1, 8, 1); // min,max,value
        sem.setShowTickLabels(true);
        sem.setMajorTickUnit(1);
        Button submit = new Button("Submit");
        Label out = new Label();

        submit.setOnAction(e -> out.setText(
            name.getText() + " | "
            + (m.isSelected() ? "Male" : "Female") + " | "
            + prog.getValue()
            + " | sem " + (int) sem.getValue()
            + " | hostel=" + hostel.isSelected()));

        HBox gender = new HBox(10, m, fm);
        VBox root = new VBox(10, name, gender, prog,
                             hostel, sem, submit, out);
        root.setPadding(new Insets(15));
        stage.setScene(new Scene(root, 330, 330));
        stage.setTitle("JavaFX Controls");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
