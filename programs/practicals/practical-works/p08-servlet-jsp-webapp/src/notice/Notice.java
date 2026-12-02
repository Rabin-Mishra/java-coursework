package notice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Model: one notice on the board (getters so JSP can read it)
public final class Notice {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");
    private final int id;
    private final String title;
    private final String body;
    private final String author;
    private final LocalDateTime posted = LocalDateTime.now();

    public Notice(int id, String title, String body, String author) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.author = author;
    }

    public int getId()        { return id; }
    public String getTitle()  { return title; }
    public String getBody()   { return body; }
    public String getAuthor() { return author; }
    public String getPosted() { return posted.format(FMT); }
}
