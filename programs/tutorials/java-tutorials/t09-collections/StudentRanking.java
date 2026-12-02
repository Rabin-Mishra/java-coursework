import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Objects in collections: sorting with Comparator, grouping with Map
public class StudentRanking {

    record Student(String name, String program, int marks) { }   // Java 16+: compact data class

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Aarav", "BE IT", 78),
                new Student("Bina", "BE Computer", 91),
                new Student("Chiran", "BE IT", 64),
                new Student("Dipesh", "BE Software", 88)));

        students.sort(Comparator.comparingInt(Student::marks).reversed());   // highest first
        System.out.println("Ranking:");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.println("  " + (i + 1) + ". " + s.name() + " (" + s.marks() + ")");
        }

        Map<String, List<String>> byProgram = new TreeMap<>();
        for (Student s : students) {
            byProgram.computeIfAbsent(s.program(), k -> new ArrayList<>()).add(s.name());
        }
        System.out.println("By program: " + byProgram);
    }
}
