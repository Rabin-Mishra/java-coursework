import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// Lab exercise 5: GridPane form + DatePicker + validation + Alert
public class RegistrationFX extends Application {
    @Override
    public void start(Stage stage) {
        TextField name = new TextField();
        RadioButton male = new RadioButton("Male"), female = new RadioButton("Female");
        ToggleGroup tg = new ToggleGroup();
        male.setToggleGroup(tg); female.setToggleGroup(tg);
        ComboBox<String> prog = new ComboBox<>();
        prog.getItems().addAll("BE Computer", "BE IT", "BE Software");
        DatePicker dob = new DatePicker();
        Button reg = new Button("Register");

        GridPane g = new GridPane();
        g.setHgap(10); g.setVgap(10); g.setPadding(new Insets(15));
        g.addRow(0, new Label("Name"), name);
        g.addRow(1, new Label("Gender"), new HBox(10, male, female));
        g.addRow(2, new Label("Programme"), prog);
        g.addRow(3, new Label("Date of birth"), dob);
        g.add(reg, 1, 4);

        reg.setOnAction(e -> {
            Alert a;
            if (name.getText().isBlank() || tg.getSelectedToggle() == null
                    || prog.getValue() == null || dob.getValue() == null) {
                a = new Alert(Alert.AlertType.ERROR, "Please fill every field.");
            } else {
                a = new Alert(Alert.AlertType.INFORMATION,
                    name.getText() + "\n" + ((RadioButton) tg.getSelectedToggle()).getText()
                    + ", " + prog.getValue() + "\nBorn " + dob.getValue());
                a.setHeaderText("Registration successful");
            }
            a.initOwner(stage);
            a.show();
        });
        stage.setScene(new Scene(g, 330, 230));
        stage.setTitle("JavaFX Registration");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
