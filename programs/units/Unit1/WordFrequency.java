import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {
        String text = "java is fun and java is powerful and java runs everywhere";
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.split(" ")) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);   // count each word
        }
        Map<String, Integer> sorted = new TreeMap<>(freq);  // alphabetical order
        for (Map.Entry<String, Integer> e : sorted.entrySet())
            System.out.println(e.getKey() + " = " + e.getValue());
    }
}
