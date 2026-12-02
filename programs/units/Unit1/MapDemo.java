import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map<String, String> capitalCities = new HashMap<>();
        capitalCities.put("Nepal", "Kathmandu");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Japan", "Tokyo");
        capitalCities.put("Nepal", "KTM");               // same key -> value REPLACED
        System.out.println(capitalCities);
        System.out.println("get(Japan) = " + capitalCities.get("Japan"));
        System.out.println("get(China) = " + capitalCities.get("China")); // missing -> null
        System.out.println("getOrDefault = " + capitalCities.getOrDefault("China", "unknown"));
        System.out.println("containsKey(India) = " + capitalCities.containsKey("India"));
        capitalCities.remove("India");

        for (String k : capitalCities.keySet()) System.out.print(k + " ");
        System.out.println();
        for (Map.Entry<String, String> e : capitalCities.entrySet())
            System.out.println("  " + e.getKey() + " -> " + e.getValue());

        Map<Integer, String> byRoll = new TreeMap<>();   // sorted by key
        byRoll.put(103, "Bikash"); byRoll.put(101, "Aarav"); byRoll.put(102, "Sita");
        System.out.println("TreeMap: " + byRoll);
        TreeMap<Integer, String> t = (TreeMap<Integer, String>) byRoll;
        System.out.println("firstKey=" + t.firstKey() + " lastKey=" + t.lastKey()
                           + " floorKey(102)=" + t.floorKey(102));

        Map<String, Integer> lhm = new LinkedHashMap<>(); // insertion order
        lhm.put("Java", 3); lhm.put("Cloud", 3); lhm.put("DevOps", 2);
        System.out.println("LinkedHashMap: " + lhm + ", values=" + lhm.values());
    }
}
