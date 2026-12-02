import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class LifecycleFX extends Application {
    public LifecycleFX() {               // created by launch()
        System.out.println("0. constructor");
    }
    @Override
    public void init() {              // before UI, no Stage yet
        System.out.println("1. init()      thread = " + Thread.currentThread().getName());
    }
    @Override
    public void start(Stage stage) {  // build and show UI
        System.out.println("2. start()     thread = " + Thread.currentThread().getName());
        stage.setTitle("Close me");
        stage.setScene(new Scene(new Label("  Close this window to trigger stop()"), 280, 60));
        stage.show();
    }
    @Override
    public void stop() {              // window closed / exit
        System.out.println("3. stop()      thread = " + Thread.currentThread().getName());
    }
    public static void main(String[] args) { launch(args); }
}
