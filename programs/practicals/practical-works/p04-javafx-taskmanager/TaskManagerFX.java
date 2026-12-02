import java.time.LocalDate;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Practical 4: Student Task Manager - layouts, controls, events and binding
public class TaskManagerFX extends Application {
    private final ObservableList<TaskItem> tasks = FXCollections.observableArrayList();
    private final ListView<TaskItem> listView = new ListView<>(tasks);  // updates automatically
    private final Label status = new Label();

    @Override
    public void start(Stage stage) {
        // ---------- TOP: title + input row (VBox containing an HBox) ----------
        Label title = new Label("My Study Tasks");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #1B2A4A;");

        TextField taskField = new TextField();
        taskField.setPromptText("What do you need to do?");
        HBox.setHgrow(taskField, Priority.ALWAYS);                 // field takes the spare width

        ComboBox<String> priorityBox =
                new ComboBox<>(FXCollections.observableArrayList("High", "Medium", "Low"));
        priorityBox.setValue("Medium");
        DatePicker duePicker = new DatePicker(LocalDate.now().plusDays(7));
        duePicker.setPrefWidth(130);
        Button addButton = new Button("Add");
        addButton.setDefaultButton(true);                          // Enter key presses it

        HBox inputRow = new HBox(8, taskField, priorityBox, duePicker, addButton);
        inputRow.setAlignment(Pos.CENTER_LEFT);
        VBox top = new VBox(10, title, inputRow);

        // ---------- RIGHT: action buttons ----------
        Button doneButton = new Button("Mark done");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear done");
        for (Button b : new Button[] {doneButton, deleteButton, clearButton}) {
            b.setMaxWidth(Double.MAX_VALUE);                       // same width for all
        }
        VBox actions = new VBox(8, doneButton, deleteButton, clearButton);
        actions.setPadding(new Insets(0, 0, 0, 10));

        // binding: these buttons are disabled while nothing is selected
        var nothingSelected = listView.getSelectionModel().selectedItemProperty().isNull();
        doneButton.disableProperty().bind(nothingSelected);
        deleteButton.disableProperty().bind(nothingSelected);

        // ---------- EVENTS ----------
        addButton.setOnAction(e -> {
            String text = taskField.getText().trim();
            if (text.isEmpty()) {
                showStatus("Please type a task first.", true);
                return;
            }
            tasks.add(new TaskItem(text, priorityBox.getValue(), duePicker.getValue()));
            taskField.clear();
            taskField.requestFocus();
            showStatus("Task added.", false);
        });
        doneButton.setOnAction(e -> toggleDone(listView.getSelectionModel().getSelectedItem()));
        deleteButton.setOnAction(e -> {
            tasks.remove(listView.getSelectionModel().getSelectedItem());
            showStatus("Task deleted.", false);
        });
        clearButton.setOnAction(e -> {
            tasks.removeIf(TaskItem::isDone);
            showStatus("Finished tasks cleared.", false);
        });
        listView.setOnMouseClicked(e -> {                          // double-click = toggle done
            if (e.getButton() == MouseButton.PRIMARY && e.getClickCount() == 2) {
                toggleDone(listView.getSelectionModel().getSelectedItem());
            }
        });

        // ---------- LAYOUT: BorderPane puts the regions together ----------
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(15));
        root.setTop(top);
        root.setCenter(listView);
        root.setRight(actions);
        root.setBottom(status);
        BorderPane.setMargin(listView, new Insets(10, 0, 10, 0));
        BorderPane.setMargin(actions, new Insets(10, 0, 0, 0));

        tasks.add(new TaskItem("Finish Java practical 4", "High", LocalDate.now().plusDays(2)));
        showStatus("Ready.", false);

        stage.setScene(new Scene(root, 640, 380));
        stage.setTitle("Task Manager - JavaFX");
        stage.show();
    }

    private void toggleDone(TaskItem t) {
        if (t == null) return;
        t.setDone(!t.isDone());
        listView.refresh();                                        // redraw the changed row
        showStatus(t.isDone() ? "Well done!" : "Marked as not done.", false);
    }

    private void showStatus(String message, boolean error) {
        long done = tasks.stream().filter(TaskItem::isDone).count();
        status.setText(message + "   |   " + tasks.size() + " task(s), " + done + " done");
        status.setStyle(error ? "-fx-text-fill: #C0392B;" : "-fx-text-fill: #1F6F78;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
