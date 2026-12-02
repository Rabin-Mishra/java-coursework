import java.util.*;
import java.util.concurrent.*;

// Lazy singleton WITHOUT synchronization, called by 8 threads at once
class Config {
    private static Config instance;
    private Config() {
        try { Thread.sleep(50); } catch (InterruptedException e) { }   // slow constructor
    }
    public static Config getInstance() {
        if (instance == null)              // two threads can both see null ...
            instance = new Config();       // ... and both create an object
        return instance;
    }
}

public class BrokenSingleton {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        Set<Config> seen = ConcurrentHashMap.newKeySet();
        List<Future<?>> fs = new ArrayList<>();
        for (int i = 0; i < 8; i++)
            fs.add(pool.submit(() -> seen.add(Config.getInstance())));
        for (Future<?> f : fs) f.get();
        pool.shutdown();
        System.out.println("distinct Config objects created: " + seen.size());
    }
}
