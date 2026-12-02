import java.time.LocalDate;

// Model class: one task in the list
public class TaskItem {
    private final String title;
    private final String priority;
    private final LocalDate due;
    private boolean done;

    public TaskItem(String title, String priority, LocalDate due) {
        this.title = title;
        this.priority = priority;
        this.due = due;
    }

    public boolean isDone()           { return done; }
    public void setDone(boolean done) { this.done = done; }
    public String getPriority()       { return priority; }

    @Override
    public String toString() {           // what the ListView shows
        return (done ? "[x] " : "[ ] ") + title + "   (" + priority + ", due " + due + ")";
    }
}
