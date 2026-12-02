// Two threads add 1,000,000 each to a shared counter
class Counter {
    private int count = 0;
    private final Object lock = new Object();

    void unsafeIncrement() { count++; }              // read-add-write: NOT atomic

    synchronized void syncIncrement() { count++; }   // synchronized METHOD (locks this)

    void blockIncrement() {
        // ... code that needs no lock could go here ...
        synchronized (lock) {                        // synchronized BLOCK (locks 'lock')
            count++;
        }
    }
    int get() { return count; }
}

public class RaceDemo {
    static int twoThreads(java.util.function.Consumer<Counter> op) throws InterruptedException {
        Counter c = new Counter();
        Runnable job = () -> { for (int i = 0; i < 1_000_000; i++) op.accept(c); };
        Thread a = new Thread(job), b = new Thread(job);
        a.start(); b.start();
        a.join();  b.join();
        return c.get();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("expected            : 2000000");
        System.out.println("unsafe              : " + twoThreads(Counter::unsafeIncrement));
        System.out.println("synchronized method : " + twoThreads(Counter::syncIncrement));
        System.out.println("synchronized block  : " + twoThreads(Counter::blockIncrement));
    }
}
