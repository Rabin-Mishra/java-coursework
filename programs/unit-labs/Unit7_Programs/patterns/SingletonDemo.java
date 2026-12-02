// 1. Eager singleton: created when the class is loaded
class AppConfig {
    private static final AppConfig INSTANCE = new AppConfig();
    private AppConfig() { System.out.println("AppConfig created"); }
    public static AppConfig getInstance() { return INSTANCE; }
    public String college() { return "Cosmos College"; }
}

// 2. Lazy + thread-safe singleton (double-checked locking)
class Logger {
    private static volatile Logger instance;
    private int lines = 0;

    private Logger() { System.out.println("Logger created"); }

    public static Logger getInstance() {
        if (instance == null) {                  // 1st check: fast
            synchronized (Logger.class) {
                if (instance == null)            // 2nd check: safe
                    instance = new Logger();
            }
        }
        return instance;
    }

    public synchronized void log(String msg) {
        System.out.println(++lines + ": " + msg);
    }
}

// 3. Enum singleton: simplest, safe from reflection/serialization
enum IdGenerator {
    INSTANCE;
    private int next = 100;
    public synchronized int nextId() { return next++; }
}

public class SingletonDemo {
    public static void main(String[] args) {
        System.out.println(AppConfig.getInstance().college());

        Logger a = Logger.getInstance();
        Logger b = Logger.getInstance();
        a.log("first message");
        b.log("second message");
        System.out.println("Same object? " + (a == b));

        System.out.println("Ids: " + IdGenerator.INSTANCE.nextId()
            + ", " + IdGenerator.INSTANCE.nextId());
    }
}
