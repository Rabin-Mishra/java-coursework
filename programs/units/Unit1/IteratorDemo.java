import java.util.*;

public class IteratorDemo {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>(List.of(85, 32, 74, 28, 91));

        // Iterator: the SAFE way to remove while looping
        Iterator<Integer> it = marks.iterator();
        while (it.hasNext()) {
            int m = it.next();
            if (m < 40) it.remove();                    // remove failed marks
        }
        System.out.println("after iterator remove: " + marks);

        // ListIterator: can go backwards and modify
        ListIterator<Integer> li = marks.listIterator(marks.size());
        System.out.print("backwards: ");
        while (li.hasPrevious()) System.out.print(li.previous() + " ");
        System.out.println();

        // forEach with a lambda
        marks.forEach(m -> System.out.print("[" + m + "] "));
        System.out.println();

        // The WRONG way: modifying inside for-each
        try {
            for (Integer m : marks)
                if (m > 80) marks.remove(m);
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException! use Iterator or removeIf");
        }
        List<Integer> l2 = new ArrayList<>(List.of(85, 32, 74, 28, 91));
        l2.removeIf(m -> m < 40);                     // modern one-liner
        System.out.println("removeIf: " + l2);
    }
}
