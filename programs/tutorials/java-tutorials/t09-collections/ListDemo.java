import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

// ArrayList and LinkedList
public class ListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();         // program to the interface
        names.add("Sita");
        names.add("Ram");
        names.add("Hari");
        names.add(1, "Gita");                           // insert at index 1
        System.out.println("ArrayList : " + names + "  size=" + names.size());
        System.out.println("get(2)    : " + names.get(2));
        names.remove("Ram");
        Collections.sort(names);
        System.out.println("Sorted    : " + names);
        System.out.println("Has Hari? : " + names.contains("Hari"));

        LinkedList<Integer> queue = new LinkedList<>(); // fast at both ends
        queue.addLast(10);
        queue.addLast(20);
        queue.addFirst(5);
        System.out.println("LinkedList: " + queue);
        System.out.println("poll()    : " + queue.poll() + " -> " + queue);

        for (String n : names) {                        // for-each loop
            System.out.print(n.toUpperCase() + " ");
        }
        System.out.println();

        names.removeIf(n -> n.startsWith("G"));         // lambda
        System.out.println("removeIf  : " + names);
    }
}
