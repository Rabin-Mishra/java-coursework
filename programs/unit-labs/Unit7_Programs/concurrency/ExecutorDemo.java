import java.util.*;
import java.util.concurrent.*;

public class ExecutorDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        // Runnable tasks: no result
        for (int i = 1; i <= 5; i++) {
            int n = i;
            pool.submit(() -> System.out.println("Task " + n
                + " on " + Thread.currentThread().getName()));
        }

        // Callable tasks: return a value through a Future
        List<Future<Long>> results = new ArrayList<>();
        for (int n : new int[] {10, 15, 20})
            results.add(pool.submit(() -> factorial(n)));
        for (Future<Long> f : results)
            System.out.println("Result: " + f.get());  // waits

        pool.shutdown();                       // accept no new tasks
        pool.awaitTermination(5, TimeUnit.SECONDS);
    }

    static long factorial(int n) {
        long f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }
}
