import java.util.*;

class Student implements Comparable<Student> {         // JDK interface
    final String name; final double cgpa;
    Student(String n, double c) { name = n; cgpa = c; }
    public int compareTo(Student o) { return Double.compare(o.cgpa, cgpa); }   // high CGPA first
    public String toString() { return name + "(" + cgpa + ")"; }
}

public class BuiltInInterfaces {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(List.of(
            new Student("Hari", 3.2), new Student("Gita", 3.9), new Student("Ram", 3.6)));
        Collections.sort(list);                          // uses Comparable
        System.out.println(list);

        Runnable task = () -> System.out.println("Runnable running in " + Thread.currentThread().getName());
        task.run();                                      // Runnable: used for threads (Unit 7)

        Comparator<Student> byName = Comparator.comparing(s -> s.name);
        list.sort(byName);
        System.out.println(list);
    }
}
