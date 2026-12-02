import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

// Practical 9 (part 1): 100 customers try to buy 1 ticket each for a 50-seat hall, all at once
public class BookingSimulation {
    static final int SEATS = 50;
    static final int CUSTOMERS = 100;

    public static void main(String[] args) throws InterruptedException {
        run("Unsafe      ", new UnsafeCounter(SEATS));
        run("synchronized", new SynchronizedCounter(SEATS));
        run("ReentrantLock", new LockCounter(SEATS));
    }

    static void run(String label, TicketCounter counter) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(10);     // 10 booking clerks
        CountDownLatch startGun = new CountDownLatch(1);              // everyone starts together
        AtomicInteger happy = new AtomicInteger();                    // customers who got a ticket

        long t0 = System.nanoTime();
        for (int c = 0; c < CUSTOMERS; c++) {
            pool.submit(() -> {
                try {
                    startGun.await();
                    if (counter.book(1)) happy.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        startGun.countDown();                                         // GO!
        pool.shutdown();
        pool.awaitTermination(30, TimeUnit.SECONDS);
        long ms = (System.nanoTime() - t0) / 1_000_000;

        boolean ok = happy.get() == SEATS && counter.available == 0;
        System.out.printf("%-13s: %s, customers with ticket %3d, %4d ms  %s%n",
                label, counter.report(),
                happy.get(), ms, ok ? "CORRECT" : "WRONG - hall oversold!");
    }
}
