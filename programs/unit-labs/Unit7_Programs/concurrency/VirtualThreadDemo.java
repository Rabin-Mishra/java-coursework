import java.time.*;
import java.util.concurrent.*;

// Java 21+: 10,000 tasks that each wait one second
public class VirtualThreadDemo {
    public static void main(String[] args) {
        Instant start = Instant.now();
        try (ExecutorService ex =
                 Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++)
                ex.submit(() -> {
                    Thread.sleep(1000);        // blocking is cheap
                    return 0;
                });
        }   // close() waits for every task
        long ms = Duration.between(start, Instant.now()).toMillis();
        System.out.println("10,000 tasks finished in " + ms + " ms");
    }
}
