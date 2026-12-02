import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<>();
        students.add("Sita");
        students.add("Bikash");
        students.addFirst("Aarav");     // O(1) at the front
        students.addLast("Gita");       // O(1) at the end
        System.out.println(students);
        System.out.println("first = " + students.getFirst() + ", last = " + students.getLast());
        students.removeFirst();
        students.removeLast();
        System.out.println("after removing both ends: " + students);
        students.add(1, "Hari");        // insert in the middle
        System.out.println(students + ", get(1) = " + students.get(1));
    }
}
