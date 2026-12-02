import java.util.concurrent.atomic.AtomicInteger;

// Race condition, and two ways to fix it
public class SyncCounter {
    // volatile: every read/write goes to memory - but ++ is STILL not atomic
    static volatile int unsafe = 0;
    static int safe = 0;
    static final AtomicInteger atomic = new AtomicInteger();

    static synchronized void safeIncrement() {        // one thread at a time
        safe++;
    }

    // run the same increment 1,000,000 times in EACH of two threads
    static void race(Runnable increment) throws InterruptedException {
        Runnable job = () -> {
            for (int i = 0; i < 1_000_000; i++) increment.run();
        };
        Thread t1 = new Thread(job);
        Thread t2 = new Thread(job);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    public static void main(String[] args) throws InterruptedException {
        race(() -> unsafe++);                          // read-add-write: NOT atomic
        race(SyncCounter::safeIncrement);
        race(atomic::incrementAndGet);                  // lock-free and atomic

        System.out.println("Expected      : 2000000");
        System.out.println("unsafe        : " + unsafe + "  <- wrong, varies per run");
        System.out.println("synchronized  : " + safe);
        System.out.println("AtomicInteger : " + atomic.get());
    }
}
