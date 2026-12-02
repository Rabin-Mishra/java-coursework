package notice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

// In-memory "database" shared by all users. Methods are synchronized because
// Tomcat serves many requests at the same time on different threads.
public final class NoticeStore {
    private static final NoticeStore INSTANCE = new NoticeStore();       // singleton
    private final List<Notice> notices = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    private NoticeStore() {
        add("Welcome to the notice board", "Login as teacher to post notices.", "admin");
        add("Java lab on Sunday", "Bring your laptops with JDK 17 and VS Code installed.", "admin");
    }

    public static NoticeStore get() { return INSTANCE; }

    public synchronized void add(String title, String body, String author) {
        notices.add(0, new Notice(nextId.getAndIncrement(), title, body, author));   // newest first
    }

    public synchronized boolean delete(int id) {
        return notices.removeIf(n -> n.getId() == id);
    }

    public synchronized List<Notice> all() {
        return Collections.unmodifiableList(new ArrayList<>(notices));            // safe copy
    }
}
