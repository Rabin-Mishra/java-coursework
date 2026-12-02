import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class LoginFX extends Application {
    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);  grid.setVgap(10);
        grid.setPadding(new Insets(25));

        Text title = new Text("Welcome");
        title.setFont(Font.font("Tahoma", 20));
        // col, row, colSpan, rowSpan
        grid.add(title, 0, 0, 2, 1);

        grid.add(new Label("User Name:"), 0, 1);
        TextField user = new TextField();
        grid.add(user, 1, 1);

        grid.add(new Label("Password:"), 0, 2);
        PasswordField pass = new PasswordField();
        grid.add(pass, 1, 2);

        Button signIn = new Button("Sign in");
        Label msg = new Label();
        grid.add(signIn, 1, 3);
        grid.add(msg, 1, 4);

        signIn.setOnAction(e -> {
            if (user.getText().equals("admin")
                    && pass.getText().equals("cosmos123")) {
                msg.setText("Login successful");
                msg.setStyle("-fx-text-fill: green;");
            } else {
                msg.setText("Invalid username or password");
                msg.setStyle("-fx-text-fill: red;");
            }
        });

        stage.setScene(new Scene(grid, 370, 250));
        stage.setTitle("JavaFX Login");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
