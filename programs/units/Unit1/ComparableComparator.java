import java.util.*;

class Student implements Comparable<Student> {
    int roll; String name; double cgpa;
    Student(int roll, String name, double cgpa) {
        this.roll = roll; this.name = name; this.cgpa = cgpa;
    }

    @Override
    public int compareTo(Student other) {          // natural ordering: by roll number
        return Integer.compare(this.roll, other.roll);
    }
    @Override
    public String toString() { return roll + "-" + name + "(" + cgpa + ")"; }
}

public class ComparableComparator {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student(103, "Bikash", 3.40));
        list.add(new Student(101, "Sita", 3.91));
        list.add(new Student(102, "Aarav", 3.72));

        Collections.sort(list);                                   // uses compareTo
        System.out.println("Comparable (by roll)  : " + list);

        list.sort(Comparator.comparing(s -> s.name));             // Comparator: by name
        System.out.println("Comparator (by name)  : " + list);

        list.sort(Comparator.comparingDouble((Student s) -> s.cgpa).reversed()); // CGPA desc
        System.out.println("Comparator (CGPA desc): " + list);

        // old-style anonymous class
        Comparator<Student> byNameLength = new Comparator<Student>() {
            public int compare(Student a, Student b) {
                return a.name.length() - b.name.length();
            }
        };
        list.sort(byNameLength);
        System.out.println("Anonymous comparator  : " + list);
    }
}
