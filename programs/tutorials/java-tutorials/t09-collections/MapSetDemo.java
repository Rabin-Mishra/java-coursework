import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

// HashMap, TreeMap and HashSet: word counting
public class MapSetDemo {
    public static void main(String[] args) {
        String text = "java is fun and java is powerful and java is everywhere";
        String[] words = text.split(" ");

        Map<String, Integer> count = new HashMap<>();          // key -> value
        for (String w : words) {
            count.put(w, count.getOrDefault(w, 0) + 1);
        }
        System.out.println("HashMap : " + count);              // order NOT guaranteed
        System.out.println("java -> " + count.get("java"));

        Map<String, Integer> sorted = new TreeMap<>(count);    // sorted by key
        System.out.println("TreeMap : " + sorted);

        Set<String> unique = new HashSet<>(Arrays.asList(words)); // no duplicates
        System.out.println("Words: " + words.length + ", unique: " + unique.size());

        for (Map.Entry<String, Integer> e : sorted.entrySet()) {
            if (e.getValue() > 1) {
                System.out.println(e.getKey() + " appears " + e.getValue() + " times");
            }
        }
    }
}
