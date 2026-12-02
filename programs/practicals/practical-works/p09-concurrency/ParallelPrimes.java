import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Practical 9 (part 2): the same job done by 1 thread and by a pool,
// showing that threads REALLY run at the same time on different CPU cores
public class ParallelPrimes {
    static final int LIMIT = 3_000_000;

    public static void main(String[] args) throws Exception {
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("CPU cores: " + cores + ", counting primes up to " + LIMIT);

        long t0 = System.nanoTime();
        long single = countPrimes(2, LIMIT);
        long singleMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.printf("1 thread  : %d primes in %d ms%n", single, singleMs);

        int threads = Math.max(2, cores);
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        t0 = System.nanoTime();
        List<Future<Long>> parts = new ArrayList<>();
        int chunk = LIMIT / threads;
        for (int i = 0; i < threads; i++) {
            int from = i * chunk + 2;
            int to = (i == threads - 1) ? LIMIT : (i + 1) * chunk + 1;
            // each part runs on its own thread
            Callable<Long> task = () -> countPrimes(from, to);
            parts.add(pool.submit(task));
        }
        long total = 0;
        for (Future<Long> f : parts) total += f.get();               // wait for and add the results
        long poolMs = (System.nanoTime() - t0) / 1_000_000;
        pool.shutdown();

        System.out.printf("%d threads : %d primes in %d ms%n", threads, total, poolMs);
        System.out.printf("Speed-up  : %.2fx  (results %s)%n", (double) singleMs / poolMs,
                total == single ? "match" : "DIFFER");
    }

    static long countPrimes(int from, int to) {
        long count = 0;
        for (int n = from; n <= to; n++) {
            if (isPrime(n)) count++;
        }
        return count;
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        for (int d = 3; (long) d * d <= n; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }
}
