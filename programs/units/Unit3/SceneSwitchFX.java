import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// Lab exercise 6: one Stage, two Scenes - switch with stage.setScene()
public class SceneSwitchFX extends Application {
    @Override
    public void start(Stage stage) {
        TextField user = new TextField();
        user.setPromptText("username");
        Button login = new Button("Login");
        VBox loginBox = new VBox(10, new Label("Please sign in"), user, login);
        loginBox.setPadding(new Insets(20));
        Scene loginScene = new Scene(loginBox, 260, 150);

        login.setOnAction(e -> {
            Label hello = new Label("Dashboard - welcome, " + user.getText() + "!");
            Button logout = new Button("Logout");
            VBox dash = new VBox(12, hello, new Label("Units: 1  2  3"), logout);
            dash.setPadding(new Insets(20));
            dash.setStyle("-fx-background-color: #e8f4ea;");
            logout.setOnAction(ev -> stage.setScene(loginScene));     // back again
            stage.setScene(new Scene(dash, 260, 150));                // switch scene
            stage.setTitle("Dashboard");
        });
        stage.setScene(loginScene);
        stage.setTitle("Login");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
