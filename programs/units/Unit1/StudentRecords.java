import java.util.*;

public class StudentRecords {
    record Student(int roll, String name, String faculty, double cgpa) {}

    public static void main(String[] args) {
        List<Student> all = new ArrayList<>();
        all.add(new Student(101, "Aarav", "IT", 3.72));
        all.add(new Student(102, "Sita", "CE", 3.91));
        all.add(new Student(103, "Bikash", "IT", 3.40));

        // List: sort by CGPA, highest first
        all.sort(Comparator.comparingDouble(Student::cgpa).reversed());
        for (Student s : all) System.out.println(s.name() + " " + s.cgpa());

        // Set: which faculties do we have? (duplicates ignored, sorted)
        Set<String> fac = new TreeSet<>();
        for (Student s : all) fac.add(s.faculty());
        System.out.println("Faculties: " + fac);

        // Map: O(1) lookup by roll number
        Map<Integer, Student> byRoll = new HashMap<>();
        for (Student s : all) byRoll.put(s.roll(), s);
        System.out.println("Roll 102: " + byRoll.get(102).name());

        // Stream: filter and collect
        List<String> top = all.stream()
                .filter(s -> s.cgpa() >= 3.6)
                .map(Student::name)
                .toList();
        System.out.println("CGPA >= 3.6: " + top);
    }
}
