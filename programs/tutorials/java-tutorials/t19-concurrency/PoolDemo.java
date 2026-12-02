import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Thread pool + Callable + Future: add 1..4,000,000 in four parallel parts
public class PoolDemo {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);   // 4 reusable worker threads
        List<Future<Long>> parts = new ArrayList<>();

        long chunk = 1_000_000;
        for (int i = 0; i < 4; i++) {
            long from = i * chunk + 1;
            long to = (i + 1) * chunk;
            Callable<Long> task = () -> {
                long sum = 0;
                for (long n = from; n <= to; n++) sum += n;
                String me = Thread.currentThread().getName();
                System.out.println(me + " summed " + from + ".." + to);
                return sum;                                    // a Callable returns a value
            };
            parts.add(pool.submit(task));                      // returns a Future immediately
        }

        long total = 0;
        for (Future<Long> f : parts) {
            total += f.get();                                  // waits for that result
        }
        pool.shutdown();                                       // always shut the pool down

        System.out.println("Total = " + total);
        System.out.println("Check = " + 4_000_000L * 4_000_001L / 2);
    }
}
