import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.stage.Stage;

// FlowPane, TilePane, StackPane and AnchorPane in one window
public class MorePanesFX extends Application {
    static TitledPane box(String title, Region content) {
        content.setPrefSize(200, 95);
        TitledPane t = new TitledPane(title, content);
        t.setCollapsible(false);
        return t;
    }
    @Override
    public void start(Stage stage) {
        FlowPane flow = new FlowPane(6, 6);                      // wraps like text
        for (String s : "Java Swing JavaFX Layout Pane Node Scene".split(" ")) flow.getChildren().add(new Button(s));

        TilePane tiles = new TilePane(6, 6);                     // equal-sized tiles
        tiles.setPrefColumns(3);
        for (int i = 1; i <= 6; i++) { Button b = new Button("T" + i); b.setMaxWidth(Double.MAX_VALUE); tiles.getChildren().add(b); }

        StackPane stack = new StackPane(                         // children on top of each other
            new Rectangle(170, 70, Color.LIGHTSTEELBLUE), new Circle(28, Color.TOMATO), new Label("on top"));

        AnchorPane anchor = new AnchorPane();                    // pinned to edges
        Button tl = new Button("top-left"), br = new Button("bottom-right");
        AnchorPane.setTopAnchor(tl, 5.0);    AnchorPane.setLeftAnchor(tl, 5.0);
        AnchorPane.setBottomAnchor(br, 5.0); AnchorPane.setRightAnchor(br, 5.0);
        anchor.getChildren().addAll(tl, br);

        GridPane all = new GridPane();
        all.setHgap(8); all.setVgap(8); all.setPadding(new Insets(8));
        all.add(box("FlowPane", flow), 0, 0);   all.add(box("TilePane", tiles), 1, 0);
        all.add(box("StackPane", stack), 0, 1); all.add(box("AnchorPane", anchor), 1, 1);
        stage.setScene(new Scene(all));
        stage.setTitle("More JavaFX Panes");
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
