// INHERITANCE: a Book IS-A LibraryItem
public class Book extends LibraryItem {
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title);                    // parent constructor first
        this.author = author;
    }

    @Override public int maxDays()       { return 14; }
    @Override public double finePerDay() { return 5.0; }
    @Override public String type()       { return "Book"; }

    @Override
    public String getTitle() {               // extends the parent's version
        return super.getTitle() + " - " + author;
    }
}
