import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

// GridPane layout + input validation
public class TempConverterFX extends Application {

    @Override
    public void start(Stage stage) {
        TextField celsius = new TextField();
        Label fahrenheit = new Label("-");
        Button convert = new Button("Convert");

        convert.setOnAction(e -> {
            try {
                double c = Double.parseDouble(celsius.getText().trim());
                fahrenheit.setText(String.format("%.1f F", c * 9 / 5 + 32));
            } catch (NumberFormatException ex) {
                fahrenheit.setText("Please enter a number");
            }
        });

        GridPane grid = new GridPane();                    // rows and columns
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.add(new Label("Celsius:"), 0, 0);             // (node, column, row)
        grid.add(celsius, 1, 0);
        grid.add(convert, 1, 1);
        grid.add(new Label("Fahrenheit:"), 0, 2);
        grid.add(fahrenheit, 1, 2);

        stage.setScene(new Scene(grid));
        stage.setTitle("Temperature Converter");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
