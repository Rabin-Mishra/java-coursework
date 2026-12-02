import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

// Concurrency utilities: AtomicInteger, ConcurrentHashMap, CountDownLatch
public class LatchDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger hits = new AtomicInteger();                 // lock-free counter
        ConcurrentHashMap<String, Integer> votes = new ConcurrentHashMap<>();
        CountDownLatch done = new CountDownLatch(4);              // wait for 4 workers

        String[] choice = {"Java", "Python", "Java", "Java"};
        for (String c : choice) {
            new Thread(() -> {
                for (int i = 0; i < 1000; i++) {
                    hits.incrementAndGet();
                    votes.merge(c, 1, Integer::sum);              // atomic update
                }
                done.countDown();                                 // one worker finished
            }).start();
        }
        done.await();                                             // block until count = 0
        System.out.println("hits  = " + hits.get());
        System.out.println("votes = " + new java.util.TreeMap<>(votes));
    }
}
