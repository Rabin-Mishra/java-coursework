import javafx.application.Application;
import javafx.stage.Stage;

public class LifecycleFX extends Application {
    @Override
    public void init() {              // before UI, no Stage yet
        System.out.println("1. init()");
    }
    @Override
    public void start(Stage stage) {  // build and show UI
        System.out.println("2. start()");
        stage.setTitle("Close me");
        stage.show();
    }
    @Override
    public void stop() {              // window closed / exit
        System.out.println("3. stop()");
    }
    public static void main(String[] args) { launch(args); }
}
