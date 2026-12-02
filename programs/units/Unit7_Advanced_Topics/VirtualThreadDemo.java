import java.time.*;
import java.util.concurrent.*;

// 10,000 tasks that each wait 1 second (like waiting for a database or web call)
public class VirtualThreadDemo {
    static long run(ExecutorService ex) throws InterruptedException {
        Instant start = Instant.now();
        try (ex) {                                       // close() waits for all tasks
            for (int i = 0; i < 10_000; i++)
                ex.submit(() -> { Thread.sleep(1000); return 0; });
        }
        return Duration.between(start, Instant.now()).toMillis();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("virtual threads      : 10,000 tasks in "
            + run(Executors.newVirtualThreadPerTaskExecutor()) + " ms");
        System.out.println("1000 platform threads: 10,000 tasks in "
            + run(Executors.newFixedThreadPool(1000)) + " ms");
    }
}
