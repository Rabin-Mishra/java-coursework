import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// Many threads updating ONE map safely with ConcurrentHashMap
public class ConcurrentMapDemo {
    public static void main(String[] args) throws InterruptedException {
        String[] votes = {"Java", "Python", "Java", "C", "Java", "Python", "Go", "Java"};
        Map<String, Integer> tally = new ConcurrentHashMap<>();

        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (int round = 0; round < 1000; round++) {               // 8000 votes in total
            for (String v : votes) {
                pool.submit(() -> tally.merge(v, 1, Integer::sum));  // atomic update
            }
        }
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);              // wait for all tasks

        System.out.println("Votes: " + new TreeMap<>(tally));
        // With a plain HashMap the counts would often be WRONG (or the map corrupted).
    }
}
