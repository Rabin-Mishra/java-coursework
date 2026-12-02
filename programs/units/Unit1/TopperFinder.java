import java.util.*;

class Student {
    String name; int marks;
    Student(String name, int marks) { this.name = name; this.marks = marks; }
    public String toString() { return name + "(" + marks + ")"; }
}

public class TopperFinder {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Aayush", 78));
        list.add(new Student("Bina", 91));
        list.add(new Student("Chiran", 85));
        list.add(new Student("Deepa", 66));

        list.sort(Comparator.comparingInt((Student s) -> s.marks).reversed());
        System.out.println("Ranking: " + list);
        System.out.println("Topper : " + list.get(0));
    }
}
