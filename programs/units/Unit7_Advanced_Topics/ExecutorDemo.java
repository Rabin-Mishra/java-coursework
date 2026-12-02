import java.util.*;
import java.util.concurrent.*;

// A thread pool runs many tasks; Callable tasks return values through Futures
public class ExecutorDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(3);   // 3 worker threads

        for (int i = 1; i <= 5; i++) {                           // Runnable: no result
            int job = i;
            pool.execute(() -> System.out.println("job " + job + " on "
                           + Thread.currentThread().getName()));
        }

        List<Future<Integer>> results = new ArrayList<>();
        for (int n : new int[]{10, 20, 30}) {                     // Callable: returns a value
            Callable<Integer> sumTo = () -> {
                int s = 0;
                for (int k = 1; k <= n; k++) s += k;
                return s;
            };
            results.add(pool.submit(sumTo));
        }
        for (Future<Integer> f : results)
            System.out.println("sum = " + f.get());               // waits for the result

        pool.shutdown();                                          // no new tasks
        System.out.println("terminated: " + pool.awaitTermination(5, TimeUnit.SECONDS));
    }
}
