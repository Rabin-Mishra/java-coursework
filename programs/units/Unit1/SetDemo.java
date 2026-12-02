import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        String[] input = {"IT", "Computer", "Software", "IT", "Civil", "Computer"};

        Set<String> hash = new HashSet<>();          // no order guaranteed
        Set<String> linked = new LinkedHashSet<>();  // insertion order
        Set<String> tree = new TreeSet<>();          // sorted order
        for (String s : input) { hash.add(s); linked.add(s); tree.add(s); }

        System.out.println("HashSet       : " + hash);
        System.out.println("LinkedHashSet : " + linked);
        System.out.println("TreeSet       : " + tree);
        System.out.println("add(\"IT\") again returns " + hash.add("IT") + " (ignored)");
        System.out.println("contains Civil? " + hash.contains("Civil")
                           + ", size = " + hash.size());

        // set operations
        Set<Integer> a = new TreeSet<>(List.of(1, 2, 3, 4));
        Set<Integer> b = new TreeSet<>(List.of(3, 4, 5));
        Set<Integer> union = new TreeSet<>(a); union.addAll(b);
        Set<Integer> inter = new TreeSet<>(a); inter.retainAll(b);
        Set<Integer> diff  = new TreeSet<>(a); diff.removeAll(b);
        System.out.println("union=" + union + " intersection=" + inter + " difference=" + diff);
    }
}
