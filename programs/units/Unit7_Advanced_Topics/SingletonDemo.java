// 1. Eager singleton: created when the class is loaded
class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();
    private AppConfig() { System.out.println("AppConfig created"); }
    public static AppConfig getInstance() { return INSTANCE; }
    public String dbUrl() { return "jdbc:mysql://localhost:3306/cosmos"; }
}

// 2. Lazy, thread-safe singleton: double-checked locking
class Logger {
    private static volatile Logger instance;          // volatile is essential
    private int lines = 0;
    private Logger() { System.out.println("Logger created"); }

    public static Logger getInstance() {
        if (instance == null) {                       // 1st check (no lock)
            synchronized (Logger.class) {
                if (instance == null)                 // 2nd check (with lock)
                    instance = new Logger();
            }
        }
        return instance;
    }
    public synchronized void log(String msg) {
        System.out.println("[LOG " + (++lines) + "] " + msg);
    }
}

// 3. Enum singleton: simplest, safe against reflection and serialization
enum IdGenerator {
    INSTANCE;
    private int next = 1000;
    public synchronized int nextId() { return next++; }
}

public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println("main started");
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();
        System.out.println("same AppConfig? " + (c1 == c2) + "  url=" + c1.dbUrl());

        Logger.getInstance().log("student added");
        Logger.getInstance().log("student deleted");     // same object, line 2
        System.out.println("same Logger? " + (Logger.getInstance() == Logger.getInstance()));

        System.out.println("ids: " + IdGenerator.INSTANCE.nextId() + ", "
                           + IdGenerator.INSTANCE.nextId());
    }
}
