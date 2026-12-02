import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    public static final int LIMIT = 2;                     // max items at a time
    private final String id;
    private final String name;
    private final List<LibraryItem> borrowed = new ArrayList<>();

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    void borrow(LibraryItem item)   { borrowed.add(item); }
    void giveBack(LibraryItem item) { borrowed.remove(item); }

    public List<LibraryItem> getBorrowed() {
        return Collections.unmodifiableList(borrowed);    // callers cannot change our list
    }
    public String getId()   { return id; }
    public String getName() { return name; }
}
