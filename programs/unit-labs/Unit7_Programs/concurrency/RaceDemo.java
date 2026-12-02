import java.util.function.Consumer;

class Counter {
    private int count = 0;

    void unsafeIncrement() { count++; }              // NOT atomic

    synchronized void syncIncrement() { count++; }   // sync METHOD

    void blockIncrement() {
        synchronized (this) {                        // sync BLOCK
            count++;
        }
    }

    int get() { return count; }
}

public class RaceDemo {
    // two threads each call op 100,000 times on one Counter
    static int twoThreads(Consumer<Counter> op)
            throws InterruptedException {
        Counter c = new Counter();
        Runnable job = () -> {
            for (int i = 0; i < 100_000; i++) op.accept(c);
        };
        Thread a = new Thread(job), b = new Thread(job);
        a.start();  b.start();
        a.join();   b.join();
        return c.get();                              // want 200000
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("unsafe       : "
            + twoThreads(Counter::unsafeIncrement));
        System.out.println("sync method  : "
            + twoThreads(Counter::syncIncrement));
        System.out.println("sync block   : "
            + twoThreads(Counter::blockIncrement));
    }
}
